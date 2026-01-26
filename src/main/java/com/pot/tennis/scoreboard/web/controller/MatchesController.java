package com.pot.tennis.scoreboard.web.controller;

import com.pot.tennis.scoreboard.domain.entity.Match;
import com.pot.tennis.scoreboard.application.service.FinishedMatchesPersistenceService;
import com.pot.tennis.scoreboard.validation.normalizer.NameNormalizer;
import com.pot.tennis.scoreboard.web.view.FinishedMatchView;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/matches")
public class MatchesController extends BaseServlet {

    private FinishedMatchesPersistenceService finishedMatchesService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        ServletContext context = config.getServletContext();
        finishedMatchesService = (FinishedMatchesPersistenceService) context.getAttribute(FinishedMatchesPersistenceService.class.getSimpleName());
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String pageParam = request.getParameter("page");
        if (pageParam == null) {
            pageParam = "1";
        }
        int page = Integer.parseInt(pageParam);
        if (page < 1) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            render(request, response, "404");
            return;
        }

        String nameFilterParam = request.getParameter("filter_by_player_name");
        String nameFilter = NameNormalizer.normalize(nameFilterParam);
        List<Match> matches = finishedMatchesService.findMatches(nameFilter, page);

        List<FinishedMatchView> finishedMatchViews = new ArrayList<>();
        for (Match match : matches) {
            FinishedMatchView matchView = new FinishedMatchView(match.getPlayer1(), match.getPlayer2(), match.getWinner());
            finishedMatchViews.add(matchView);
        }
        int totalPages = finishedMatchesService.getTotalPages(nameFilter);
        Map<String, Object> modelView = new HashMap<>();
        modelView.put("finishedMatchViews", finishedMatchViews);
        modelView.put("filter", nameFilterParam);
        modelView.put("page", page);
        modelView.put("totalPages", totalPages);
        render(request, response, "matches", modelView);
    }
}
