package com.aymane.wschat.controller;

import com.aymane.wschat.model.ChatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    /**
     * Reçoit les messages envoyés vers /app/chat.send
     * Le résultat retourné est automatiquement diffusé vers /topic/public
     * (grâce à @SendTo) à TOUS les clients abonnés à ce topic.
     */
    @MessageMapping("/chat.send")
    @SendTo("/topic/public")
    public ChatMessage sendMessage(ChatMessage message) {
        return message;
    }

    /**
     * Reçoit l'événement "un utilisateur rejoint le chat", envoyé vers /app/chat.addUser
     * On stocke le pseudo dans les attributs de la session WebSocket, pour pouvoir
     * le retrouver plus tard (par exemple lors de la déconnexion).
     */
    @MessageMapping("/chat.addUser")
    @SendTo("/topic/public")
    public ChatMessage addUser(ChatMessage message, SimpMessageHeaderAccessor headerAccessor) {
        headerAccessor.getSessionAttributes().put("username", message.getSender());
        return message;
    }
}
