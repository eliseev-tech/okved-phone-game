package ru.eliseevtech.game.controller;

import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.eliseevtech.game.model.GameResult;
import ru.eliseevtech.game.service.PhoneOkvedGameService;

@RestController
@RequestMapping("/api/game")
@RequiredArgsConstructor
public class GameController {

    private final PhoneOkvedGameService gameService;

    @PostMapping("/okved-by-phone")
    public ResponseEntity<GameResult> findOkved(@RequestBody PhoneRequest request) {
        GameResult result = gameService.play(request.phone());
        if (!result.isSuccess()) {
            return ResponseEntity.badRequest().body(result);
        }
        return ResponseEntity.ok(result);
    }

    public record PhoneRequest(@NotBlank String phone) {
    }

}
