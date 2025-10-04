package com.example.ghostnetfishing.dto;

import com.example.ghostnetfishing.entities.GhostNetState;

import java.util.Date;
import java.util.UUID;

public class GhostNetsMinimumDTO {
    private UUID id;
    private Double latitude;
    private Double longitude;
    private Integer sizeInQm;
    private Date reportingDate;
    private GhostNetState state;

    public GhostNetsMinimumDTO(){

    }

    public GhostNetsMinimumDTO(
            UUID id,
            Double latitude,
            Double longitude,
            Integer sizeInQm,
            Date reportingDate,
            GhostNetState state) {
        this.id = id;
        this.latitude = latitude;
        this.longitude = longitude;
        this.sizeInQm = sizeInQm;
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
}
