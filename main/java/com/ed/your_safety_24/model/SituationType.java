package com.ed.your_safety_24.model;

public enum SituationType {
    FIRE("Пожежа"),
    FLOOD("Повінь"),
    EARTHQUAKE("Землетрус"),
    CHEMICAL_LEAK("Хімічна втечка"),
    MEDICAL_EMERGENCY("Медична надзвичайна ситуація"),
    WORKPLACE_ACCIDENT("Робоча аварія"),
    TERRORISM("Терористична загроза"),
    NATURAL_DISASTER("Природна катастрофа"),
    POWER_OUTAGE("Відключення електроенергії"),
    GAS_LEAK("Втечка газу");

    private final String description;

    SituationType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
