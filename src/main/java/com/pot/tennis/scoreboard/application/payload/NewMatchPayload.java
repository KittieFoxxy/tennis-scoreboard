package com.pot.tennis.scoreboard.application.payload;

import com.pot.tennis.scoreboard.validation.constraint.DifferentPlayers;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@DifferentPlayers
public record NewMatchPayload(
        @NotBlank(message = "Player's name is required")
        @Size(min = 3, max = 20, message = "Player name length must be between {min} and {max}")
        @Pattern(
                regexp = "^$|^[\\p{L}]+([\\s-][\\p{L}]+)*$",
                message = "Player's name must contain only letters"
        )
        String p1Name,

        @NotBlank(message = "Player's name is required")
        @Size(min = 3, max = 20, message = "Player name length must be between {min} and {max}")
        @Pattern(
                regexp = "^$|^[\\p{L}]+([\\s-][\\p{L}]+)*$",
                message = "Player's name must contain only letters"
        )
        String p2Name
) {
}
