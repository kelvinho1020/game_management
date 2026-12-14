package com.example.gameservice.service;

import com.example.gameservice.dto.GameRequestDTO;
import com.example.gameservice.dto.GameResponseDTO;
import com.example.gameservice.exception.GameNotFoundException;
import com.example.gameservice.exception.TitleAlreadyExistsException;
import com.example.gameservice.grpc.PlaytimeServiceGrpcClient;
import com.example.gameservice.kafka.KafkaProducer;
import com.example.gameservice.mapper.GameMapper;
import com.example.gameservice.model.Game;
import com.example.gameservice.repository.GameRepository;
import org.springframework.stereotype.Service;
import playtime.GetPlaytimeResponse;

import java.util.List;
import java.util.UUID;

@Service
public class GameService {
    private final GameRepository gameRepository;
    private final PlaytimeServiceGrpcClient playtimeServiceGrpcClient;
    private final KafkaProducer kafkaProducer;

    // dependency injections
    public GameService(
            GameRepository gameRepository,
            PlaytimeServiceGrpcClient playtimeServiceGrpcClient,
            KafkaProducer kafkaProducer
    ) {
        this.gameRepository = gameRepository;
        this.playtimeServiceGrpcClient = playtimeServiceGrpcClient;
        this.kafkaProducer = kafkaProducer;
    }

    public List<GameResponseDTO> getGames(UUID userId) {
        List<Game> games = gameRepository.findByUserId(userId);

        List<GameResponseDTO> gameResponseDTOs = games.stream().map(game -> GameMapper.toDTO(game)).toList();

        return gameResponseDTOs;
    }

    public GameResponseDTO createGame(UUID userId, GameRequestDTO gameRequestDTO) {
        if (gameRepository.existsByTitleAndUserId(gameRequestDTO.getTitle(), userId)) {
            throw new TitleAlreadyExistsException("This game already exists " + " " + gameRequestDTO.getTitle());
        }

        Game game = GameMapper.toModel(gameRequestDTO);
        game.setUserId(userId);
        Game newGame = gameRepository.save(game);

        kafkaProducer.sendEvent(newGame);
        return GameMapper.toDTO(newGame);
    }

    public GameResponseDTO updateGame(UUID userId, UUID id, GameRequestDTO gameRequestDTO) {
        Game game = findOwnGame(userId, id);

        if (gameRepository.existsByTitleAndUserIdAndIdNot(gameRequestDTO.getTitle(), userId, id)) {
            throw new TitleAlreadyExistsException("This game already exists " + " " + gameRequestDTO.getTitle());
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

    public void deleteGame(UUID userId, UUID id) {
        Game game = findOwnGame(userId, id);
        gameRepository.delete(game);
    }

    // Game detail = game data from our DB + playtime from playtime-service (gRPC)
    public GameResponseDTO getGame(UUID userId, UUID id) {
        Game game = findOwnGame(userId, id);

        GetPlaytimeResponse response = playtimeServiceGrpcClient.getPlaytimeRecord(game.getId().toString());

        GameResponseDTO dto = GameMapper.toDTO(game);
        dto.setPlaytimeMinutes(response.getMinutes());
        return dto;
    }

    // Another user's game is treated as "not found", so we do not leak that it exists
    private Game findOwnGame(UUID userId, UUID id) {
        return gameRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new GameNotFoundException("Game not found with ID: " + id));
    }
}
