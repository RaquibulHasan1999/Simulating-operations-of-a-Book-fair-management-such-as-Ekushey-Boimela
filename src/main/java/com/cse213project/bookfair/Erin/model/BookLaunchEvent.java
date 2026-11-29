package com.cse213project.bookfair.Erin.model;

import java.io.Serializable;

public class BookLaunchEvent implements Serializable {
    private String eventId;
    private String title;
    private String venue;
    private String date;
    private String timeSlot;
    private String chiefGuest;
    private String speakers;

    public BookLaunchEvent(String eventId, String title, String venue, String date, String timeSlot) {
        this.eventId = eventId;
        this.title = title;
        this.venue = venue;
        this.date = date;
        this.timeSlot = timeSlot;
        this.chiefGuest = "Not Assigned";
        this.speakers = "Not Assigned";
    }

    public String getEventId() { return eventId; }
    public String getTitle() { return title; }
    public String getVenue() { return venue; }
    public String getDate() { return date; }
    public String getTimeSlot() { return timeSlot; }
    public String getChiefGuest() { return chiefGuest; }
    public String getSpeakers() { return speakers; }

    public void setChiefGuest(String chiefGuest) { this.chiefGuest = chiefGuest; }
    public void setSpeakers(String speakers) { this.speakers = speakers; }

    @Override
    public String toString() {
        return eventId + " - " + title;
    }
}