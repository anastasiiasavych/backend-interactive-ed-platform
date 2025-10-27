package com.ed.your_safety_24.enums;

public enum SafetyGuideType {
    PREVENTION("Профілактика"),
    ACTION("Дії у випадку"),
    FIRST_RESPONSE("Перша допомога"),
    EVACUATION("Евакуація"),
    EQUIPMENT_USE("Використання обладнання"),
    FIRST_AID("Перша медична допомога"),
    SIGNALS("Сигнали та знаки"),
    CHECKLIST("Перевірочний список"),
    PROCEDURE("Процедура"),
    REGULATIONS("Правила"),
    INSPECTION("Перевірка"),
    MAINTENANCE("Технічне обслуговування"),
    TESTING("Перевірка"),
    MONITORING("Моніторинг"),
    REPORTING("Звітність"),
    DOCUMENTATION("Документація"),
    TRAINING("Навчання"),
    EXERCISE("Вправа"),
    SIMULATION("Симуляція"),
    ASSESSMENT("Оцінка"),
    AUDIT("Аудит"),
    CERTIFICATION("Сертифікація"),
    INSURANCE("Страхування"),
    LEGAL("Юридична"),
    ENVIRONMENTAL("Екологічна"),
    FIRE_SAFETY("Пожежна безпека"),
    CHEMICAL_SAFETY("Хімічна безпека"),
    RADIATION_SAFETY("Радіаційна безпека"),
    BIOLOGICAL_SAFETY("Біологічна безпека"),
    NUCLEAR_SAFETY("Ядерна безпека"),
    CYBER_SAFETY("Кібербезпека"),
    SPACE_SAFETY("Космічна безпека"),
    TRANSPORT_SAFETY("Безпека на транспорті"),
    WORKPLACE_SAFETY("Безпека праці"),
    EQUIPMENT_SAFETY("Безпека обладнання");

    private final String description;

    SafetyGuideType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public static SafetyGuideType fromString(String text) {
        for (SafetyGuideType type : values()) {
            if (type.name().equalsIgnoreCase(text)) {
                return type;
            }
        }
        throw new IllegalArgumentException("No enum constant " + text);
    }
}
