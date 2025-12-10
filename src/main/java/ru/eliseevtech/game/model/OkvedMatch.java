package ru.eliseevtech.game.model;

/**
 * @param matchedDigits длина совпавшего суффикса
 * @param fallback      была ли применена резервная стратегия
 */
public record OkvedMatch(String code, String name, int matchedDigits, boolean fallback) {

}
