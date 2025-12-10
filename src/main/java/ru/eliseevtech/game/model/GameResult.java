package ru.eliseevtech.game.model;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Value;

/**
 * Итоговый результат игры.
 */
@Value
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class GameResult {

    boolean success;
    String error;

    String normalizedPhone;
    String okvedCode;
    String okvedName;
    int matchedDigits;
    boolean fallback;

    public static GameResult error(String error) {
        return new GameResult(false, error, null, null, null, 0, false);
    }

    public static GameResult success(String phone, OkvedMatch match) {
        return new GameResult(
                true,
                null,
                phone,
                match.code(),
                match.name(),
                match.matchedDigits(),
                match.fallback()
        );
    }

}
