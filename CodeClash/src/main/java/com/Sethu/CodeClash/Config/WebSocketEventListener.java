package com.Sethu.CodeClash.Config;

import com.Sethu.CodeClash.Services.PairingService;
import com.Sethu.CodeClash.Services.RedisService;
import com.Sethu.CodeClash.Services.SubmissionService;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

import java.security.Principal;

/**
 * Handles a dropped WebSocket session: forfeits any active match (leave = loss) and
 * cleans up the waiting queue + username->session map so nothing leaks.
 */
@Component
public class WebSocketEventListener {

    private final PairingService pairingService;
    private final RedisService redisService;
    private final SubmissionService submissionService;

    public WebSocketEventListener(PairingService pairingService, RedisService redisService,
                                  SubmissionService submissionService) {
        this.pairingService = pairingService;
        this.redisService = redisService;
        this.submissionService = submissionService;
    }

    @EventListener
    public void handleDisconnect(SessionDisconnectEvent event) {
        Principal user = event.getUser();
        if (user == null) {
            return;
        }
        String username = user.getName();
        System.out.println("[WS DISCONNECT] Cleaning up user: " + username);
        submissionService.forfeitActiveMatch(username); // leave = loss for any active match
        pairingService.removePendingRequest(username);  // drop from Redis waiting queue
        redisService.removeSession(username);           // drop username -> sessionId mapping
    }
}
