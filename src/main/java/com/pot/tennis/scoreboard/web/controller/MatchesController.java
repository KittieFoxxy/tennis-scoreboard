package com.pot.tennis.scoreboard.web.controller;

import com.pot.tennis.scoreboard.application.service.FinishedMatchesPersistenceService;
import com.pot.tennis.scoreboard.domain.entity.MatchWithTotalCount;
import com.pot.tennis.scoreboard.validation.normalizer.NameNormalizer;
import com.pot.tennis.scoreboard.web.mapper.MatchMapper;
import com.pot.tennis.scoreboard.web.view.FinishedMatchView;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/matches")
public class MatchesController extends BaseServlet {

    private FinishedMatchesPersistenceService finishedMatchesService;
    private final MatchMapper matchMapper = MatchMapper.INSTANCE;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        ServletContext context = config.getServletContext();
        finishedMatchesService = (FinishedMatchesPersistenceService) context.getAttribute(FinishedMatchesPersistenceService.class.getSimpleName());
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String pageParam = request.getParameter("page");
        int page = parsePage(pageParam);

        String nameFilterParam = request.getParameter("filter_by_player_name");
        String nameFilter = NameNormalizer.normalize(nameFilterParam);

        List<MatchWithTotalCount> results = finishedMatchesService.findMatches(nameFilter, page);
        long totalMatches = results.stream()
                .findFirst()
                .map(MatchWithTotalCount::count)
                .orElse(0L);
        int totalPages = finishedMatchesService.getTotalPages(totalMatches);

        List<FinishedMatchView> finishedMatchViews = results.stream()
                .map(MatchWithTotalCount::match)
                .map(matchMapper::toFinishedView)
                .toList();

        Map<String, Object> modelView = new HashMap<>();
        modelView.put("finishedMatchViews", finishedMatchViews);
        modelView.put("filter", nameFilterParam);
        modelView.put("page", page);
        modelView.put("totalPages", totalPages);
        render(request, response, "matches", modelView);
    }

    private int parsePage(String page) {
        try {
            int p = Integer.parseInt(page);
            return Math.max(p, 1);
        } catch (NumberFormatException e) {
            return 1;
        }
    }
}
