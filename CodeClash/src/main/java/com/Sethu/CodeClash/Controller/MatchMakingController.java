package com.Sethu.CodeClash.Controller;

import com.Sethu.CodeClash.Services.PairingService;
import com.Sethu.CodeClash.Services.RedisService;
import com.Sethu.CodeClash.DTO.PairRequest;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.stereotype.Controller;

@Controller
public class MatchMakingController {

    private final PairingService pairingService;
    private final RedisService redisService;

    public MatchMakingController(PairingService pairingService, RedisService redisService) {
        this.pairingService = pairingService;
        this.redisService = redisService;
    }
    @MessageMapping("/pair")
    public void pairUser(@Payload PairRequest pairRequest, SimpMessageHeaderAccessor headerAccessor) {
        // Trust the authenticated principal (set from the JWT at handshake) over the message body.
        String username = headerAccessor.getUser() != null
                ? headerAccessor.getUser().getName()
                : pairRequest.getUsername();
        if (username == null || username.isEmpty()) {
            System.out.println("[ERROR] Received empty username in pairUser method");
            return;
        }

        String sessionId = headerAccessor.getSessionId();

        if (sessionId == null) {
            System.out.println("[ERROR] Session ID is null");
            return;
        }


        System.out.println("[STOMP INTERCEPTOR] STOMP Command: SEND");
        System.out.println("[PAIR REQUEST] Username: " + username);

        // Log session ID for debugging
        System.out.println("[DEBUG] Session ID: " + sessionId);

        // Store username to session ID mapping in Redis (db1)
        if (!username.equals("unknown")) {
            redisService.saveSession(username, sessionId);
            pairingService.pair(username);
        } else {
            System.out.println("[ERROR] Username is null or unknown");
        }
    }
}
