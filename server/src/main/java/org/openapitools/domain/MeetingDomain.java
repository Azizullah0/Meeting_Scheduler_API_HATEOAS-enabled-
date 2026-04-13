package org.openapitools.domain;

import java.util.ArrayList;
import java.util.List;

public class MeetingDomain {

    private String id;
    private String title;
    private List<TimeSlotDomain> slots = new ArrayList<>();
    private List<VoteDomain> votes = new ArrayList<>();

    public MeetingDomain() {
    }

    public MeetingDomain(String id, String title) {
        this.id = id;
        this.title = title;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) { this.id = id; }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) { this.title = title; }

    public List<TimeSlotDomain> getSlots() {
        return slots;
    }

    public List<VoteDomain> getVotes() {
        return votes;
    }
}