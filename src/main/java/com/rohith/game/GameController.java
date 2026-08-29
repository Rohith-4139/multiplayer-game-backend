package com.rohith.game;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class GameController {

    private final MatchmakingService service;

    public GameController(MatchmakingService service) {
        this.service = service;
    }

    @PostMapping("/players/register")
    public ResponseEntity<Player> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(service.register(request.username()));
    }

    @PostMapping("/matchmaking/queue/{username}")
    public ResponseEntity<Map<String, String>> queue(@PathVariable String username) {
        return ResponseEntity.ok(Map.of(
                "username", username,
                "result", service.enqueue(username)
        ));
    }

    @GetMapping("/rooms")
    public List<GameRoom> rooms() {
        return service.getRooms();
    }

    @GetMapping("/leaderboard")
    public Map<String, Integer> leaderboard() {
        return service.getLeaderboard();
    }

    public record RegisterRequest(@NotBlank String username) {}
}
