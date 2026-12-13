package com.example.gameservice.mapper;

import com.example.gameservice.dto.GameRequestDTO;
import com.example.gameservice.dto.GameResponseDTO;
import com.example.gameservice.model.Game;

public class GameMapper {
    public static GameResponseDTO toDTO(Game game) {
        GameResponseDTO gameDTO = new GameResponseDTO();
        gameDTO.setId(game.getId().toString());
        gameDTO.setTitle(game.getTitle());
        gameDTO.setPlayed(game.getPlayed());
        gameDTO.setScore(game.getScore());
        gameDTO.setComment(game.getComment());
        gameDTO.setUpdatedDate(game.getUpdatedDate());

        return gameDTO;
    }

    public static Game toModel(GameRequestDTO gameRequestDTO) {
        Game game = new Game();
        game.setTitle(gameRequestDTO.getTitle());
        game.setPlayed(gameRequestDTO.getPlayed());
        game.setScore(gameRequestDTO.getScore());
        game.setComment(gameRequestDTO.getComment());

        return game;
    }
}
