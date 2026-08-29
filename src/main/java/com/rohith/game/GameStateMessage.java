package com.rohith.game;

public record GameStateMessage(
        String roomId,
        String player,
        String action
) {}
