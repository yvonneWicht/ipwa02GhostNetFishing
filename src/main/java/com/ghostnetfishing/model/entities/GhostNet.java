package com.ghostnetfishing.model.entities;


import com.ghostnetfishing.model.enums.GhostNetState;
import jakarta.persistence.*;

import java.util.Date;
import java.util.UUID;

@Entity
public class GhostNet {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    // Alternativ könnte man den Geography-Datentyp nutzen, um z. B. Umkreissuchen effizient in SQL auszuführen.
    // Für die Fallstudie habe ich mich jedoch für Double entschieden, da dies einfacher zu implementieren ist“
    //Wrapper-Klassen da nullable, wichtig für leere Datenbankfelder,
    // damit keine Verwechslungen mit 0 entstehen
    private Double latitude;
    private Double longitude;
    private Integer sizeInQm;
    private Date reportingDate; //Automatisch als Timestamp

    @Enumerated(EnumType.STRING)
    private GhostNetState state; //Default ist gemeldet

    private String reporterFirstName;
    private String reporterLastName;

    @ManyToOne(fetch = FetchType.EAGER) //wird immer geladen, lazy würde nur bei explizitem aufruf von getUser() laden, ich kann eager nutzen, da ich durch meine DTO-Schicht die Daten sowieso nur lade, wenn ein user eingeloggt ist
    @JoinColumn(name = "recovering_user_id", referencedColumnName="id", nullable = true)
    private User recoveringUser;

    private Date lastChangesDate;
    @ManyToOne(fetch = FetchType.EAGER) //wird immer geladen, lazy würde nur bei explizitem aufruf von getUser() laden, ich kann eager nutzen, da ich durch meine DTO-Schicht die Daten sowieso nur lade, wenn ein user eingeloggt ist
    @JoinColumn(name = "last_changes_user_id", referencedColumnName="id", nullable = true)
    private User lastChangesUser;

    //Name und Vorname mit in die Tabelle, mehrere anonyme Meldungen würden sonst zu doppelten User-Einträgen in der DB führen

    public GhostNet() {

    }

    public GhostNet(Double latitude, Double longitude, Integer sizeInQm, String reporterFirstName, String reporterLastName, Date reportingDate, GhostNetState state) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.sizeInQm = sizeInQm;
        this.reporterFirstName = reporterFirstName;
        this.reporterLastName = reporterLastName;
        this.reportingDate = reportingDate;
        this.state = state;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public Integer getSizeInQm() {
        return sizeInQm;
    }

    public void setSizeInQm(Integer sizeInQm) {
        this.sizeInQm = sizeInQm;
    }

    public Date getReportingDate() {
        return reportingDate;
    }

    public void setReportingDate(Date reportingDate) {
        this.reportingDate = reportingDate;
    }

    public GhostNetState getState() {
        return state;
    }

    public void setState(GhostNetState state) {
        this.state = state;
    }

    public String getReporterFirstName() {
        return reporterFirstName;
    }

    public void setReporterFirstName(String reporterFirstName) {
        this.reporterFirstName = reporterFirstName;
    }

    public String getReporterLastName() {
        return reporterLastName;
    }

    public void setReporterLastName(String reporterLastName) {
        this.reporterLastName = reporterLastName;
    }

    public User getRecoveringUser() {
        return recoveringUser;
    }

    public void setRecoveringUser(User recoveringUser) {
        this.recoveringUser = recoveringUser;
    }

    public Date getLastChangesDate() {
        return lastChangesDate;
    }

    public void setLastChangesDate(Date lastChangesDate) {
        this.lastChangesDate = lastChangesDate;
    }

    public User getLastChangesUser() {
        return lastChangesUser;
    }

    public void setLastChangesUser(User lastChangesUser) {
        this.lastChangesUser = lastChangesUser;
    }
}