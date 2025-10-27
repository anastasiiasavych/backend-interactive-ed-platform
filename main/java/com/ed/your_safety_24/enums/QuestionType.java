package com.ed.your_safety_24.enums;

public enum QuestionType {
    MULTIPLE_CHOICE("Вибір з варіантів"),
    SINGLE_CHOICE("Один варіант"),
    TRUE_FALSE("Правда/Брехня"),
    SORTING("Сортування"),
    MATCHING("Відповідності"),
    FILL_IN_THE_BLANK("Виконання пропусків"),
    DRAG_DROP("Перетягування"),
    HOT_SPOTS("Активні зони"),
    CASE_STUDY("Кейс-стаді"),
    TIMED_QUIZ("Тайм-тест"),
    GROUPED_QUESTIONS("Групові питання"),
    SEQUENCE_QUESTIONS("Послідовні питання");

    private final String description;

    QuestionType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
