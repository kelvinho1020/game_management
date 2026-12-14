package com.example.gameservice.controller;

import com.example.gameservice.dto.GameRequestDTO;
import com.example.gameservice.dto.GameResponseDTO;
import com.example.gameservice.dto.validators.CreateGameValidationGroup;
import com.example.gameservice.service.GameService;
import jakarta.validation.Valid;
import jakarta.validation.groups.Default;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/games") // http://localhost:4000/games
// Every endpoint needs the X-User-Id header. api-gateway adds it after checking the JWT
public class GameController {
    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping
    public ResponseEntity<List<GameResponseDTO>> getGames(@RequestHeader("X-User-Id") UUID userId) {
        List<GameResponseDTO> games = gameService.getGames(userId);

        return ResponseEntity.ok().body(games);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GameResponseDTO> getGame(@RequestHeader("X-User-Id") UUID userId, @PathVariable UUID id) {
        GameResponseDTO game = gameService.getGame(userId, id);

        return ResponseEntity.ok().body(game);
    }

    @PostMapping
    public ResponseEntity<GameResponseDTO> createGame(
            @RequestHeader("X-User-Id") UUID userId,
            @Validated({Default.class, CreateGameValidationGroup.class}) @RequestBody GameRequestDTO gameRequestDTO) {
        GameResponseDTO gameResponseDTO = gameService.createGame(userId, gameRequestDTO);

        return ResponseEntity.ok().body(gameResponseDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GameResponseDTO> updateGame(
            @RequestHeader("X-User-Id") UUID userId,
            @PathVariable UUID id, @Validated({Default.class}) @RequestBody GameRequestDTO gameRequestDTO) {
        GameResponseDTO gameResponseDTO = gameService.updateGame(userId, id, gameRequestDTO);

        return ResponseEntity.ok().body(gameResponseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGame(@RequestHeader("X-User-Id") UUID userId, @PathVariable UUID id) {
        gameService.deleteGame(userId, id);
        return ResponseEntity.noContent().build();
    }
}
