package com.safvan.beans;

import org.springframework.lang.Nullable;

public class TrainDTO {

    @Nullable
    private Long trainNo;

    @Nullable
    private String trainName;

    @Nullable
    private String fromStation;

    @Nullable
    private String toStation;

    @Nullable
    private Integer seats;

    @Nullable
    private Double fare;

    // Constructors
    public TrainDTO() {}

    public TrainDTO(Long trainNo, String trainName, String fromStation, String toStation, Integer seats, Double fare) {
        this.trainNo = trainNo;
        this.trainName = trainName;
        this.fromStation = fromStation;
        this.toStation = toStation;
        this.seats = seats;
        this.fare = fare;
    }

    // Getters and Setters
    public Long getTrainNo() {
        return trainNo;
    }

    public void setTrainNo(Long trainNo) {
        this.trainNo = trainNo;
    }

    public String getTrainName() {
        return trainName;
    }

    public void setTrainName(String trainName) {
        this.trainName = trainName;
    }

    public String getFromStation() {
        return fromStation;
    }

    public void setFromStation(String fromStation) {
        this.fromStation = fromStation;
    }

    public String getToStation() {
        return toStation;
    }

    public void setToStation(String toStation) {
        this.toStation = toStation;
    }

    public Integer getSeats() {
        return seats;
    }

    public void setSeats(Integer seats) {
        this.seats = seats;
    }

    public Double getFare() {
        return fare;
    }

    public void setFare(Double fare) {
        this.fare = fare;
    }

    @Override
    public String toString() {
        return "TrainDTO [trainNo=" + trainNo + ", trainName=" + trainName + ", fromStation=" + fromStation
                + ", toStation=" + toStation + ", seats=" + seats + ", fare=" + fare + "]";
    }
}
