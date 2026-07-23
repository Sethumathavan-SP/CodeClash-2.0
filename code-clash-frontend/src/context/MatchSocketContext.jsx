import { createContext, useContext, useEffect, useRef, useState, useCallback } from 'react';
import { Client } from '@stomp/stompjs';
import SockJS from 'sockjs-client';
import { useAuth } from './AuthContext';

/**
 * One STOMP-over-SockJS connection for the whole authenticated session.
 *
 * It lives above the router so navigating /queue -> /arena does NOT close the
 * socket — the backend treats a socket close during an ACTIVE match as a
 * forfeit (WebSocketEventListener), so a per-page connection would forfeit the
 * moment you entered the arena.
 *
 * Backend contract (CodeClash2):
 *   handshake : SockJS  GET {BASE}/connect?token=<jwt>   (WebSocketInterceptor)
 *   send pair : /app/pair            { username }        (principal from jwt is trusted)
 *   match     : /user/queue/pair     MatchFoundResponse
 *   result    : /user/queue/result   MatchResultResponse
 */

const BASE_URL = import.meta.env.VITE_API_BASE_URL;
// In dev with Vite proxy, use relative path; in prod, use absolute backend URL
const WS_URL = import.meta.env.DEV ? '/connect' : `${BASE_URL}/connect`;
const MatchSocketContext = createContext(null);

export function MatchSocketProvider({ children }) {
  const { user, token } = useAuth();
  const clientRef = useRef(null);

  const [connected, setConnected] = useState(false);
  const [seeking, setSeeking] = useState(false);
  const [matchFound, setMatchFound] = useState(null);   // MatchFoundResponse
  const [matchResult, setMatchResult] = useState(null); // MatchResultResponse

  useEffect(() => {
    if (!token || !user?.username) return;

    const client = new Client({
      webSocketFactory: () =>
        new SockJS(WS_URL, null, { withCredentials: false }),
      // Auth rides in the STOMP CONNECT frame (survives all SockJS transports).
      connectHeaders: { Authorization: token },
      reconnectDelay: 4000,
      heartbeatIncoming: 4000,
      heartbeatOutgoing: 4000,
      onConnect: () => {
        setConnected(true);
        client.subscribe('/user/queue/pair', (msg) => {
          try {
            const data = JSON.parse(msg.body);
            setMatchFound(data);
            // survive an arena refresh (there is no GET /match endpoint)
            try { sessionStorage.setItem(`cc_match_${data.matchId}`, msg.body); } catch { /* ignore */ }
          } catch { /* ignore malformed frame */ }
        });
        client.subscribe('/user/queue/result', (msg) => {
          try { setMatchResult(JSON.parse(msg.body)); } catch { /* ignore */ }
        });
      },
      onDisconnect: () => setConnected(false),
      onWebSocketClose: () => setConnected(false),
    });

    clientRef.current = client;
    client.activate();

    return () => {
      clientRef.current = null;
      setConnected(false);
      client.deactivate();
    };
  }, [token, user?.username]);

  // (Re)publish the pair request whenever we're seeking and (re)connected.
  useEffect(() => {
    if (seeking && connected && clientRef.current?.connected) {
      clientRef.current.publish({
        destination: '/app/pair',
        body: JSON.stringify({ username: user?.username }),
      });
    }
  }, [seeking, connected, user?.username]);

  useEffect(() => { if (matchFound) setSeeking(false); }, [matchFound]);

  const findMatch = useCallback(() => {
    setMatchResult(null);
    setMatchFound(null);
    setSeeking(true);
  }, []);

  const clearMatch = useCallback(() => {
    setMatchFound(null);
    setMatchResult(null);
  }, []);

  /**
   * Leave the current match / queue as a forfeit. The only backend hook for
   * "I quit" is a socket disconnect, so we bounce the connection: disconnect
   * (backend forfeits the active match + drops us from the waiting queue) then
   * reconnect so the rest of the session keeps working.
   */
  const forfeit = useCallback(() => {
    setSeeking(false);
    setMatchFound(null);
    setMatchResult(null);
    const c = clientRef.current;
    if (c) {
      Promise.resolve(c.deactivate()).then(() => c.activate());
    }
  }, []);

  return (
    <MatchSocketContext.Provider
      value={{ connected, seeking, matchFound, matchResult, setMatchResult, findMatch, clearMatch, forfeit }}
    >
      {children}
    </MatchSocketContext.Provider>
  );
}

export function useMatchSocket() {
  return useContext(MatchSocketContext);
}
