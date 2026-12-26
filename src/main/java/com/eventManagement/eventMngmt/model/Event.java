package com.eventManagement.eventMngmt.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.util.Date;

@Entity
public class Event {
    @Id
    private Integer id;
    private String title;
    private String description;
    private String venue;
    private Date datetime;
    private int seatLimit;

    public Event(Date datetime, String desc, int id, int seatLimit, String title, String venue) {
        this.datetime = datetime;
        this.description = desc;
        this.id = id;
        this.seatLimit = seatLimit;
        this.title = title;
        this.venue = venue;
    }
    public Event(){}

    public Date getDatetime() {
        return datetime;
    }

    public void setDatetime(Date datetime) {
        this.datetime = datetime;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSeatLimit() {
        return seatLimit;
    }

    public void setSeatLimit(int seatLimit) {
        this.seatLimit = seatLimit;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }
}
