package ru.eliseevtech.game.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.eliseevtech.game.model.GameResult;
import ru.eliseevtech.game.model.OkvedMatch;

@Service
@RequiredArgsConstructor
public class PhoneOkvedGameService {

    private final PhoneNormalizer phoneNormalizer;
    private final OkvedMatcher okvedMatcher;

    public GameResult play(String rawPhone) {
        var normalization = phoneNormalizer.normalize(rawPhone);
        if (!normalization.valid()) {
            return GameResult.error(normalization.error());
        }

        String normalized = normalization.normalizedPhone();
        String digits = normalized.replaceAll("\\D", "");

        OkvedMatch match = okvedMatcher
                .findBestSuffixMatch(digits)
                .orElseGet(() -> okvedMatcher.fallbackByHash(digits));

        return GameResult.success(normalized, match);
    }

}
