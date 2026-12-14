package com.example.gameservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    // Owner of this game. The user lives in auth-service's DB, so no foreign key
    @NotNull
    private UUID userId;

    // Not unique on its own anymore: two users can both have "Zelda"
    @NotNull
    private String title;

    @NotNull
    private Boolean played;

    @Min(0)
    @Max(5)
    private Integer score;

    private String comment;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDate addedDate;

    @UpdateTimestamp
    private LocalDateTime updatedDate;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Boolean getPlayed() {
        return played;
    }

    public void setPlayed(Boolean played) {
        this.played = played;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public LocalDate getAddedDate() {
        return addedDate;
    }

    public LocalDateTime getUpdatedDate() {
        return updatedDate;
    }
}
