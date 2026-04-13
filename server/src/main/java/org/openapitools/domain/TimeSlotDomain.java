package org.openapitools.domain;

import java.time.OffsetDateTime;

public class TimeSlotDomain {
    private String id;
    private OffsetDateTime startTime;
    private OffsetDateTime endTime;

    public TimeSlotDomain() {}

    public TimeSlotDomain(String id, OffsetDateTime startTime, OffsetDateTime endTime) {
        this.id = id;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public OffsetDateTime getStartTime() { return startTime; }
    public void setStartTime(OffsetDateTime startTime) { this.startTime = startTime; }

    public OffsetDateTime getEndTime() { return endTime; }
    public void setEndTime(OffsetDateTime endTime) { this.endTime = endTime; }
}