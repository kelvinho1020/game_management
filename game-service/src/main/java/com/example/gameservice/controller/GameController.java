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
public class GameController {
    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping
    public ResponseEntity<List<GameResponseDTO>> getGames() {
        List<GameResponseDTO> games = gameService.getGames();

        return ResponseEntity.ok().body(games);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GameResponseDTO> getGame(@PathVariable UUID id) {
        GameResponseDTO game = gameService.getGame(id);

        return ResponseEntity.ok().body(game);
    }

    @PostMapping
    public ResponseEntity<GameResponseDTO> createGame(
            @Validated({Default.class, CreateGameValidationGroup.class}) @RequestBody GameRequestDTO gameRequestDTO) {
        GameResponseDTO gameResponseDTO = gameService.createGame(gameRequestDTO);

        return ResponseEntity.ok().body(gameResponseDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GameResponseDTO> updateGame(
            @PathVariable UUID id, @Validated({Default.class}) @RequestBody GameRequestDTO gameRequestDTO) {
        GameResponseDTO gameResponseDTO = gameService.updateGame(id, gameRequestDTO);

        return ResponseEntity.ok().body(gameResponseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGame(@PathVariable UUID id) {
        gameService.deleteGame(id);
        return ResponseEntity.noContent().build();
    }
}
