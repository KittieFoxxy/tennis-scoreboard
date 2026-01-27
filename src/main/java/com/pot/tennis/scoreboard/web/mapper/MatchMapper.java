package com.pot.tennis.scoreboard.web.mapper;

import com.pot.tennis.scoreboard.application.match.ActiveMatch;
import com.pot.tennis.scoreboard.domain.entity.Match;
import com.pot.tennis.scoreboard.domain.entity.Player;
import com.pot.tennis.scoreboard.web.view.FinishedMatchView;
import com.pot.tennis.scoreboard.web.view.MatchResultView;
import com.pot.tennis.scoreboard.web.view.MatchScoreView;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

import java.util.UUID;

@Mapper
public interface MatchMapper {

    MatchMapper INSTANCE = Mappers.getMapper(MatchMapper.class);

    @Mappings({
            @Mapping(source = "player1", target = "p1"),
            @Mapping(source = "player2", target = "p2")
    })
    FinishedMatchView toFinishedView(Match match);

    @Mapping(source = "uuid", target = "matchId")
    @Mapping(source = "activeMatch.player1", target = "p1")
    @Mapping(source = "activeMatch.player2", target = "p2")
    @Mapping(source = "activeMatch.score", target = "score")
    MatchScoreView toScoreView(UUID uuid, ActiveMatch activeMatch);

    @Mapping(source = "activeMatch.player1", target = "p1")
    @Mapping(source = "activeMatch.player2", target = "p2")
    @Mapping(source = "activeMatch.score", target = "score")
    @Mapping(source = "winner", target = "winner")
    MatchResultView toResultView(ActiveMatch activeMatch, Player winner);
}
