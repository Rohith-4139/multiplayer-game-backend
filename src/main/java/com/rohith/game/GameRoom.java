package com.rohith.game;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class GameRoom {
    private final String roomId;
    private final List<String> players = new CopyOnWriteArrayList<>();

    public GameRoom(String roomId) {
        this.roomId = roomId;
    }

    public String getRoomId() {
        return roomId;
    }

    public List<String> getPlayers() {
        return players;
    }

    public void addPlayer(String username) {
        players.add(username);
    }
}
