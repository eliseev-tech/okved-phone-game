package ru.eliseevtech.game.service;

import org.springframework.stereotype.Component;
import ru.eliseevtech.game.model.PhoneNormalizationResult;

/**
 * Нормализация российского мобильного номера к формату +79XXXXXXXXX.
 */
@Component
public class PhoneNormalizer {

    public PhoneNormalizationResult normalize(String raw) {
        if (raw == null || raw.isBlank()) {
            return new PhoneNormalizationResult(false, null, "Phone is empty");
        }

        String digits = raw.replaceAll("\\D", "");
        if (digits.length() == 10 && digits.startsWith("9")) {
            // 9XXXXXXXXX -> +79XXXXXXXXX
            return ok("+7" + digits);
        }

        if (digits.length() == 11 && (digits.startsWith("79") || digits.startsWith("89"))) {
            // 79XXXXXXXXX или 89XXXXXXXXX
            if (digits.charAt(0) == '8') {
                digits = "7" + digits.substring(1);
            }
            return ok("+" + digits);
        }

        return new PhoneNormalizationResult(false, null,
                "Cannot normalize phone to Russian mobile format +79XXXXXXXXX");
    }

    private PhoneNormalizationResult ok(String normalized) {
        return new PhoneNormalizationResult(true, normalized, null);
    }

}
