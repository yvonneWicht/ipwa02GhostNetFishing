//Separation of Concerns, hier alles was Schnittstelle zu Datenbank ist

package com.example.ghostnetfishing.dto;

import com.example.ghostnetfishing.entities.GhostNetState;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.Date;

public class GhostNetReportDTO {
    @NotNull(message = "Latitude darf nicht leer sein.")
    private Double latitude;
    @NotNull(message = "Longitude darf nicht leer sein.")
    private Double longitude;
    @NotNull(message = "Geschätzte Größe in m² darf nicht leer sein.")
    @Positive(message = "Geschätzte Größe in m² muss größer als 0 sein.")
    private Integer sizeInQm;
    private GhostNetState state;
    private Date reportingDate;
    @NotBlank(message = "Vorname darf nicht leer sein.")
    private String reporterFirstName;
    @NotBlank(message = "Nachname darf nicht leer sein.")
    private String reporterLastName;

    public GhostNetReportDTO(){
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

    public GhostNetState getState() {
        return state;
    }

    public void setState(GhostNetState state) {
        this.state = state;
    }

    public Date getReportingDate() {
        return reportingDate;
    }

    public void setReportingDate(Date reportingDate) {
        this.reportingDate = reportingDate;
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
}
