package com.pot.tennis.scoreboard.web.controller;

import com.pot.tennis.scoreboard.application.payload.NewMatchPayload;
import com.pot.tennis.scoreboard.application.service.OngoingMatchesService;
import com.pot.tennis.scoreboard.application.service.PlayerService;
import com.pot.tennis.scoreboard.domain.entity.Player;
import com.pot.tennis.scoreboard.validation.normalizer.NameNormalizer;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.ConstraintViolation;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@WebServlet("/new-match")
public class NewMatchController extends BaseServlet {

    private PlayerService playerService;
    private OngoingMatchesService ongoingMatchesService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        ServletContext context = config.getServletContext();
        playerService = (PlayerService) context.getAttribute(PlayerService.class.getSimpleName());
        ongoingMatchesService = (OngoingMatchesService) context.getAttribute(OngoingMatchesService.class.getSimpleName());
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        render(request, response, "new-match");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        NewMatchPayload payload = new NewMatchPayload(
                NameNormalizer.normalize(request.getParameter("playerOneName")),
                NameNormalizer.normalize(request.getParameter("playerTwoName"))
        );

        Set<ConstraintViolation<NewMatchPayload>> violations = validator.validate(payload);
        if (!violations.isEmpty()) {
            renderFormWithErrors(response, payload, violations, request);
            return;
        }

        Player player1 = playerService.findOrRegisterPlayer(payload.p1Name());
        Player player2 = playerService.findOrRegisterPlayer(payload.p2Name());
        UUID newMatchId = ongoingMatchesService.startMatch(player1, player2);

        response.sendRedirect(request.getContextPath() + "/match-score?uuid=" + newMatchId);
    }

    private void renderFormWithErrors(HttpServletResponse response,
                                      NewMatchPayload payload,
                                      Set<ConstraintViolation<NewMatchPayload>> violations,
                                      HttpServletRequest request) throws IOException {

        Map<String, String> errors = new HashMap<>();
        for (ConstraintViolation<NewMatchPayload> v : violations) {
            String key = v.getPropertyPath() == null ? "" : v.getPropertyPath().toString();
            if (key.isBlank()) key = "global";
            errors.putIfAbsent(key, v.getMessage());
        }

        Map<String, Object> model = new HashMap<>();
        model.put("errors", errors);
        model.put("playerOneName", payload.p1Name() == null ? "" : payload.p1Name());
        model.put("playerTwoName", payload.p2Name() == null ? "" : payload.p2Name());

        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        render(request, response, "new-match", model);
    }
}
