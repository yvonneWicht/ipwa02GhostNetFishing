package com.example.ghostnetfishing.dto;

import com.example.ghostnetfishing.entities.GhostNet;
import com.example.ghostnetfishing.entities.GhostNetState;
import com.example.ghostnetfishing.entities.User;

import java.util.Date;
import java.util.UUID;

public class GhostNetsFullDTO {
    private UUID id;
    private Double latitude;
    private Double longitude;
    private Integer sizeInQm;
    private Date reportingDate;
    private GhostNetState state;
    private String reporterFirstName;
    private String reporterLastName;
    private String reporterPhoneNumber;
    private User recoveringUser;

    public GhostNetsFullDTO() {}

    public GhostNetsFullDTO(
            UUID id,
            Double latitude,
            Double longitude,
            Integer sizeInQm,
            Date reportingDate,
            GhostNetState state,
            String reporterFirstName,
            String reporterLastName,
            String reporterPhoneNumber,
            User recoveringUser) {
        this.id = id;
        this.latitude = latitude;
        this.longitude = longitude;
        this.sizeInQm = sizeInQm;
        this.reportingDate = reportingDate;
        this.state = state;
        this.reporterFirstName = reporterFirstName;
        this.reporterLastName = reporterLastName;
        this.reporterPhoneNumber = reporterPhoneNumber;
        this.recoveringUser = recoveringUser;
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

    public String getReporterPhoneNumber() {
        return reporterPhoneNumber;
    }

    public void setReporterPhoneNumber(String reporterPhoneNumber) {
        this.reporterPhoneNumber = reporterPhoneNumber;
    }

    public User getRecoveringUser() {
        return recoveringUser;
    }

    public void setRecoveringUser(User recoveringUser) {
        this.recoveringUser = recoveringUser;
    }
}
