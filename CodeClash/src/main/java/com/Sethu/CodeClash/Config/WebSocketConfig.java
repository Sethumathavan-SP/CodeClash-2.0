package com.Sethu.CodeClash.Config;

import com.Sethu.CodeClash.Security.JwtService;
import org.jspecify.annotations.NonNull;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.config.ChannelRegistration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    private final WebSocketInterceptor webSocketInterceptor;
    private final CustomHandshakeHandler customHandshakeHandler;
    private final JwtService jwtService;

    public WebSocketConfig(WebSocketInterceptor webSocketInterceptor, CustomHandshakeHandler customHandshakeHandler,
                           JwtService jwtService) {
        this.webSocketInterceptor = webSocketInterceptor;
        this.customHandshakeHandler = customHandshakeHandler;
        this.jwtService = jwtService;
    }

    // Authenticate on the STOMP CONNECT frame: the token rides in a STOMP header, which
    // (unlike the handshake URL query) survives every SockJS transport. This sets the
    // session Principal used by @MessageMapping handlers and convertAndSendToUser.
    @Override
    public void configureClientInboundChannel(ChannelRegistration registration) {
        registration.interceptors(new ChannelInterceptor() {
            @Override
            public Message<?> preSend(@NonNull Message<?> message, @NonNull MessageChannel channel) {
                StompHeaderAccessor accessor =
                        MessageHeaderAccessor.getAccessor(message, StompHeaderAccessor.class);
                if (accessor != null && StompCommand.CONNECT.equals(accessor.getCommand())) {
                    String token = accessor.getFirstNativeHeader("Authorization");
                    if (token != null && token.startsWith("Bearer ")) {
                        token = token.substring(7);
                    }
                    if (token == null || !jwtService.validateToken(token)) {
                        throw new IllegalArgumentException("Missing or invalid token on STOMP CONNECT");
                    }
                    String username = jwtService.extractUsername(token);
                    accessor.setUser(() -> username);
                }
                return message;
            }
        });
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        config.enableSimpleBroker("/queue", "/topic");
        config.setApplicationDestinationPrefixes("/app");
        config.setUserDestinationPrefix("/user");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/connect")
            .setHandshakeHandler(customHandshakeHandler)
            .addInterceptors(webSocketInterceptor)
            .setAllowedOriginPatterns("*")
            .withSockJS()
            // Auth is via the STOMP CONNECT header, not a JSESSIONID cookie. Turning off the
            // cookie requirement stops SockJS from sending credentialed XHRs cross-origin,
            // which otherwise fail CORS (no Access-Control-Allow-Credentials on the response).
            .setSessionCookieNeeded(false);
    }
}

