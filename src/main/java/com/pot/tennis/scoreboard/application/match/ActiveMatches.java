package com.pot.tennis.scoreboard.application.match;

import com.pot.tennis.scoreboard.domain.model.PlayerSide;
import com.pot.tennis.scoreboard.domain.model.Score;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

public class ActiveMatches {

    private final Map<UUID, ActiveMatchModel> matches = new ConcurrentHashMap<>();

    public UUID add(ActiveMatchModel match) {
        UUID id = UUID.randomUUID();
        matches.put(id, match);
        return id;
    }

    public Score.State updateScore(UUID uuid, PlayerSide player) {
        AtomicReference<Score.State> stateRef = new AtomicReference<>();

        matches.computeIfPresent(uuid, (_, match) -> {
            stateRef.set(match.score().up(player));
            return match;
        });

        return Optional.ofNullable(stateRef.get())
                .orElseThrow(() -> new IllegalArgumentException("Match not found"));
    }

    public Optional<ActiveMatch> findById(UUID uuid) {
        return Optional.ofNullable(matches.get(uuid)).map(m -> new ActiveMatch(m.player(PlayerSide.ONE), m.player(PlayerSide.TWO), m.score()));
    }

    public Optional<ActiveMatch> removeById(UUID uuid) {
        return Optional.ofNullable(matches.remove(uuid)).map(m -> new ActiveMatch(m.player(PlayerSide.ONE), m.player(PlayerSide.TWO), m.score()));
    }

}
