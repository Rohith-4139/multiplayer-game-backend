package com.rohith.game;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

@Service
public class MatchmakingService {

    private final Map<String, Player> players = new ConcurrentHashMap<>();
    private final Map<String, GameRoom> rooms = new ConcurrentHashMap<>();
    private final Queue<String> queue = new ConcurrentLinkedQueue<>();
    private final Map<String, Integer> scores = new ConcurrentHashMap<>();

    public Player register(String username) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be blank");
        }

        Player player = new Player(username);
        players.put(username, player);
        scores.putIfAbsent(username, 0);
        return player;
    }

    public synchronized String enqueue(String username) {
        if (!players.containsKey(username)) {
            throw new IllegalArgumentException("Player is not registered");
        }

        if (!queue.contains(username)) {
            queue.offer(username);
        }

        if (queue.size() >= 2) {
            String first = queue.poll();
            String second = queue.poll();

            String roomId = "room-" + UUID.randomUUID().toString().substring(0, 8);
            GameRoom room = new GameRoom(roomId);
            room.addPlayer(first);
            room.addPlayer(second);
            rooms.put(roomId, room);

            return roomId;
        }

        return "QUEUED";
    }

    public List<GameRoom> getRooms() {
        return new ArrayList<>(rooms.values());
    }

    public Map<String, Integer> getLeaderboard() {
        return Map.copyOf(scores);
    }

    public void addScore(String username, int points) {
        scores.computeIfPresent(username, (key, oldScore) -> oldScore + points);
    }
}
