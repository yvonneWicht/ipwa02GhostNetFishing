// In Fallstudie erwähnen, dass die Lösung weniger flexibel ist, und falls sich in den Anforderungen herausstellt,
// das sich Status ändern können oder eine leichtere Pflege gewollt ist Refactoring zu einer Datenbanktabelle
// durch diese Implementierung wird wenig Code-Overhead erzeugt, da keine CRUD-Methoden nötig sind

package com.example.ghostnetfishing.entities;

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
