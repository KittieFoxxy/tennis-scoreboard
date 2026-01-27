package com.pot.tennis.scoreboard.application.service;

import com.pot.tennis.scoreboard.application.match.ActiveMatch;
import com.pot.tennis.scoreboard.domain.entity.Match;
import com.pot.tennis.scoreboard.domain.entity.MatchWithTotalCount;
import com.pot.tennis.scoreboard.domain.model.Score;

import java.util.List;

public interface FinishedMatchesPersistenceService {

    void saveFinishedMatch(ActiveMatch finishedMatch, Score.State state);

    List<MatchWithTotalCount> findMatches(String nameFilter, int pageNumber);

    int getTotalPages(long totalCount);
}
