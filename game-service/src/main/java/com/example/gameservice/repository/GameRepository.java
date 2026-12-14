package com.example.gameservice.repository;

import com.example.gameservice.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface GameRepository extends JpaRepository<Game, UUID> {
    List<Game> findByUserId(UUID userId);
    Optional<Game> findByIdAndUserId(UUID id, UUID userId);
    boolean existsByTitleAndUserId(String title, UUID userId);
    boolean existsByTitleAndUserIdAndIdNot(String title, UUID userId, UUID id);
}
