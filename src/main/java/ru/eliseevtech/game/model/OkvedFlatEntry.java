package ru.eliseevtech.game.model;

/**
 * Плоское представление кода ОКВЭД для поиска совпадений.
 *
 * @param digits только цифры из code, без точек и букв
 */
public record OkvedFlatEntry(String code, String name, String digits) {

}
