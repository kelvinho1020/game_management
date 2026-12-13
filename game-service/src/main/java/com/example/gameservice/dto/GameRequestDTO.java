package com.example.gameservice.dto;

import com.example.gameservice.dto.validators.CreateGameValidationGroup;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class GameRequestDTO {
    @NotBlank(message = "Title is required")
    @Size(max = 100, message = "Title cannot exceed 100 characters")
    private String title;

    @NotNull(groups = CreateGameValidationGroup.class, message = "Played is required")
    private Boolean played;

    @Min(value = 0, message = "Score must be at least 0")
    @Max(value = 5, message = "Score cannot exceed 5")
    private Integer score;

    @Size(max = 255, message = "Comment cannot exceed 255 characters")
    private String comment;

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
}
