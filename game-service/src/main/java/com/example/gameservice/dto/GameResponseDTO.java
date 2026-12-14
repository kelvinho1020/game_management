package com.example.gameservice.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class GameResponseDTO {
    private String id;
    private String title;
    private Integer score;
    private String comment;
    private Boolean played;
    private LocalDateTime updatedDate;
    // only filled in GET /games/{id}, comes from playtime-service via gRPC
    private Integer playtimeMinutes;
    // no need to return
    // private LocalDate addedDate;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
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

    public Boolean getPlayed() {
        return played;
    }

    public void setPlayed(Boolean played) {
        this.played = played;
    }

    public LocalDateTime getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(LocalDateTime updatedDate) {
        this.updatedDate = updatedDate;
    }

    public Integer getPlaytimeMinutes() {
        return playtimeMinutes;
    }

    public void setPlaytimeMinutes(Integer playtimeMinutes) {
        this.playtimeMinutes = playtimeMinutes;
    }
}
