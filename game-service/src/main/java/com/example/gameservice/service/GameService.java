package com.example.gameservice.service;

import com.example.gameservice.dto.GameRequestDTO;
import com.example.gameservice.dto.GameResponseDTO;
import com.example.gameservice.exception.GameNotFoundException;
import com.example.gameservice.exception.TitleAlreadyExistsException;
import com.example.gameservice.mapper.GameMapper;
import com.example.gameservice.model.Game;
import com.example.gameservice.repository.GameRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class GameService {
    private final GameRepository gameRepository;

    // dependency injections
    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public List<GameResponseDTO> getGames() {
        List<Game> games = gameRepository.findAll();

        List<GameResponseDTO> gameResponseDTOs = games.stream().map(game -> GameMapper.toDTO(game)).toList();

        return gameResponseDTOs;
    }

    public GameResponseDTO createGame(GameRequestDTO gameRequestDTO) {
        if (gameRepository.existsByTitle(gameRequestDTO.getTitle())) {
            throw new TitleAlreadyExistsException("This game already exists " + " " + gameRequestDTO.getTitle());
        }

        Game newGame = gameRepository.save(GameMapper.toModel(gameRequestDTO));
        return GameMapper.toDTO(newGame);
    }

    public GameResponseDTO updateGame(UUID id, GameRequestDTO gameRequestDTO) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new GameNotFoundException("Game not found with ID: " + id));

        if (gameRepository.existsByTitleAndIdNot(gameRequestDTO.getTitle(), id)) {
            throw new TitleAlreadyExistsException("This game not exists " + " " + gameRequestDTO.getTitle());
        }

        game.setTitle(gameRequestDTO.getTitle());
        game.setComment(gameRequestDTO.getComment());
        if(gameRequestDTO.getPlayed() != null) {
            game.setPlayed(gameRequestDTO.getPlayed());
        }
        game.setScore(gameRequestDTO.getScore());

        Game updatedGame = gameRepository.save(game);
        return GameMapper.toDTO(updatedGame);
    }

    public void deleteGame(UUID id) {
        gameRepository.deleteById((id));
    }
}
