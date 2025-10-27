package com.ed.your_safety_24.model;

public enum ImageType {
    SITUATION_OVERVIEW("Загальний огляд ситуації"),
    ACTION_INSTRUCTIONS("Інструкції до дії"),
    EQUIPMENT_USE("Використання обладнання"),
    SAFETY_SYMBOLS("Знаки безпеки"),
    ESCAPE_ROUTE("Маршрут виходу"),
    DAMAGE_ASSESSMENT("Оцінка ушкоджень"),
    FIRST_AID("Перша допомога"),
    EQUIPMENT_CHECKLIST("Перелік обладнання"),
    SAFETY_EQUIPMENT("Засоби безпеки"),
    WARNING_SIGNALS("Попереджувальні сигналі"),
    EVACUATION_MAP("План евакуації"),
    MEDICAL_KIT("Аптечка"),
    FIRE_EXTINGUISHER("Вогнегасник"),
    GAS_MASK("Протигаз"),
    SAFETY_VEST("Жилет безпеки"),
    WARNING_SIGN("Попереджувальний знак"),
    EMERGENCY_EXIT("Вихід"),
    FIRST_AID_KIT("Аптечка першої допомоги"),
    FIRE_ALARM("Вогнепожежна сигналізація"),
    GAS_DETECTION("Виявлення газу"),
    CHEMICAL_PROTECTION("Хімічна захиста"),
    MEDICAL_EQUIPMENT("Медичне обладнання");

    private final String description;

    ImageType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
