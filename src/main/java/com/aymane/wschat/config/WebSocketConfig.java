package com.aymane.wschat.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // Le endpoint auquel les clients se connectent : ws://localhost:8080/ws
        // withSockJS() active le fallback pour les environnements qui bloquent WebSocket
        registry.addEndpoint("/ws")
                .setAllowedOriginPatterns("*")
                .withSockJS();
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // Les messages envoyés par le client vers "/app/..." iront vers un @MessageMapping
        registry.setApplicationDestinationPrefixes("/app");

        // Broker EN MÉMOIRE, intégré à Spring, pas de serveur externe nécessaire.
        // Il gère les abonnements et diffuse les messages vers /topic et /queue.
        registry.enableSimpleBroker("/topic", "/queue");
    }
}
