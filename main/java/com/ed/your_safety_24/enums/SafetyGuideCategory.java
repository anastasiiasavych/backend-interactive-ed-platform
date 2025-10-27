package com.ed.your_safety_24.enums;

public enum SafetyGuideCategory {
    FIRE_SAFETY("Пожежна безпека"),
    CHEMICAL_SAFETY("Хімічна безпека"),
    MEDICAL_SAFETY("Медична безпека"),
    ELECTRICAL_SAFETY("Електрична безпека"),
    WORKPLACE_SAFETY("Безпека праці"),
    ENVIRONMENTAL_SAFETY("Екологічна безпека"),
    FIRST_AID("Перша допомога"),
    EVACUATION("Евакуація"),
    EMERGENCY_RESPONSE("Дії у випадку аварії"),
    PREVENTION("Профілактика аварій"),
    EQUIPMENT_SAFETY("Безпека обладнання"),
    TRANSPORT_SAFETY("Безпека на транспорті"),
    FIRE_PREVENTION("Профілактика пожеж"),
    GAS_LEAK("Злив газу"),
    ELECTRICAL_FAILURE("Електричні аварії"),
    NATURAL_DISASTERS("Природні стихії"),
    TERRORISM("Тероризм"),
    INDUSTRIAL_SAFETY("Промислова безпека"),
    RADIATION_SAFETY("Радіаційна безпека"),
    FOOD_SAFETY("Безпека харчування"),
    WATER_SAFETY("Безпека води"),
    FIRE_EXTINGUISHING("Тушіння пожеж"),
    FLOOD_SAFETY("Повінь"),
    EARTHQUAKE_SAFETY("Землетрус"),
    STORM_SAFETY("Буря"),
    TORNADO_SAFETY("Торнадо"),
    HURRICANE_SAFETY("Ураган"),
    TSUNAMI_SAFETY("Цунамі"),
    LANDSLIDE_SAFETY("Сели"),
    MUDFLOW_SAFETY("Грязеві потоци"),
    AVALANCHE_SAFETY("Снігові лавини"),
    VOLCANIC_SAFETY("Вулканічна діяльність"),
    SPACE_SAFETY("Космічна безпека"),
    CYBER_SAFETY("Кібербезпека"),
    BIOLOGICAL_SAFETY("Біологічна безпека"),
    NUCLEAR_SAFETY("Ядерна безпека");

    private final String description;

    SafetyGuideCategory(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public static SafetyGuideCategory fromString(String text) {
        for (SafetyGuideCategory category : values()) {
            if (category.name().equalsIgnoreCase(text)) {
                return category;
            }
        }
        throw new IllegalArgumentException("No enum constant " + text);
    }
}
