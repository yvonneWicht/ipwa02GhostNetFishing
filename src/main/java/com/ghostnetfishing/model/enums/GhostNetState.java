package com.ghostnetfishing.model.enums;

public enum GhostNetState {
    REPORTED("Gemeldet"),
    RECOVERY_PENDING("Bergung bevorstehend"),
    RECOVERED("Geborgen"),
    MISSING("Verschollen");

    private String stateName;

    private GhostNetState(String stateName) {
        this.stateName = stateName;
    }

    public String getStateName() {
        return stateName;
    }
}
