package com.rohith.game;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class GameWebSocketController {

    @MessageMapping("/game/update")
    @SendTo("/topic/game-state")
    public GameStateMessage update(GameStateMessage message) {
        return message;
    }
}
