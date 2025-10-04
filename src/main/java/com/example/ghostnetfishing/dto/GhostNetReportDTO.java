//Separation of Concerns, hier alles was Schnittstelle zu Datenbank ist

package com.example.ghostnetfishing.dto;

import com.example.ghostnetfishing.entities.GhostNetState;

import java.util.Date;

public class GhostNetReportDTO {
    private Double latitude;
    private Double longitude;
    private Integer sizeInQm;
    private GhostNetState state;
    private Date reportingDate;
    private String reporterFirstName;
    private String reporterLastName;
    private String reporterPhoneNumber;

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

    public String getReporterPhoneNumber() {
        return reporterPhoneNumber;
    }

    public void setReporterPhoneNumber(String reporterPhoneNumber) {
        this.reporterPhoneNumber = reporterPhoneNumber;
    }
}
