package ru.eliseevtech.game.model;

/**
 * Результат нормализации телефона.
 *
 * @param normalizedPhone +79XXXXXXXXX
 */
public record PhoneNormalizationResult(boolean valid, String normalizedPhone, String error) {

}
