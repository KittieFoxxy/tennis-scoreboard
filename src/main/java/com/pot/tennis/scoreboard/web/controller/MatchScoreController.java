package com.pot.tennis.scoreboard.web.controller;

import com.pot.tennis.scoreboard.application.match.ActiveMatch;
import com.pot.tennis.scoreboard.application.service.FinishedMatchesPersistenceService;
import com.pot.tennis.scoreboard.application.service.MatchScoreCalculationService;
import com.pot.tennis.scoreboard.application.service.OngoingMatchesService;
import com.pot.tennis.scoreboard.domain.entity.Player;
import com.pot.tennis.scoreboard.domain.model.PlayerSide;
import com.pot.tennis.scoreboard.domain.model.Score;
import com.pot.tennis.scoreboard.web.mapper.MatchMapper;
import com.pot.tennis.scoreboard.web.view.MatchResultView;
import com.pot.tennis.scoreboard.web.view.MatchScoreView;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;

@WebServlet("/match-score")
public class MatchScoreController extends BaseServlet {

    private OngoingMatchesService ongoingMatchesService;
    private MatchScoreCalculationService scoreService;
    private FinishedMatchesPersistenceService finishedMatchesService;
    private final MatchMapper matchMapper = MatchMapper.INSTANCE;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        ServletContext context = config.getServletContext();
        ongoingMatchesService = (OngoingMatchesService) context.getAttribute(OngoingMatchesService.class.getSimpleName());
        scoreService = (MatchScoreCalculationService) context.getAttribute(MatchScoreCalculationService.class.getSimpleName());
        finishedMatchesService = (FinishedMatchesPersistenceService) context.getAttribute(FinishedMatchesPersistenceService.class.getSimpleName());
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String uuid = request.getParameter("uuid");
        if (uuid == null || uuid.isBlank()) {
            throw new IllegalArgumentException("Match's UUID is required");
        }
        UUID matchUuid = UUID.fromString(uuid);
        ActiveMatch activeMatch = ongoingMatchesService.requireActiveMatch(matchUuid);
        if (activeMatch == null) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            render(request, response, "404");
            return;
        }
        MatchScoreView scoreView = matchMapper.toScoreView(matchUuid, activeMatch);
        render(request, response, "match-score", Map.of("view", scoreView));
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String uuidParam = request.getParameter("uuid");
        if (uuidParam == null || uuidParam.isBlank()) {
            throw new IllegalArgumentException("Match's UUID is required");
        }
        UUID matchId = UUID.fromString(uuidParam);
        String winnerParam = request.getParameter("winner");
        if (winnerParam == null || winnerParam.isBlank()) {
            throw new IllegalArgumentException("Match's Winner is required");
        }
        PlayerSide winner = PlayerSide.valueOf(winnerParam);
        Score.State state = scoreService.pointWonBy(matchId, winner);
        if (Score.State.ON_GOING == state) {
            response.sendRedirect(getServletContext().getContextPath() + "/match-score?uuid=" + matchId);
            return;
        }
        ActiveMatch finishedMatch = ongoingMatchesService.finishMatch(matchId);
        finishedMatchesService.saveFinishedMatch(finishedMatch, state);
        Player winnerPlayer = finishedMatch.winner(winner);
        MatchResultView resultView = matchMapper.toResultView(finishedMatch, winnerPlayer);
        render(request, response, "match-result", Map.of("view", resultView));
    }
}
