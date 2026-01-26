package com.pot.tennis.scoreboard.validation.constraint;

import com.pot.tennis.scoreboard.application.payload.NewMatchPayload;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class DifferentPlayersValidator implements ConstraintValidator<DifferentPlayers, NewMatchPayload> {
    @Override
    public boolean isValid(NewMatchPayload payload, ConstraintValidatorContext context) {
        if (payload == null) {
            return true;
        }

        String p1 = payload.p1Name();
        String p2 = payload.p2Name();

        if (p1 == null || p2 == null) {
            return true;
        }

        if (p1.isBlank() || p2.isBlank()) {
            return true;
        }

        boolean valid = !p1.strip().equalsIgnoreCase(p2.strip());
        if (!valid) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(
                            "Players must be different")
                    .addPropertyNode("global")
                    .addConstraintViolation();
        }

        return valid;
    }
}
