package org.openapitools.domain;

public class VoteDomain {
    private String id;
    private String slotId;
    private String user;
    private String availability; // e.g. "true"/"false"/"maybe" matching generated enum values

    public VoteDomain() {}

    public VoteDomain(String id, String slotId, String user, String availability) {
        this.id = id;
        this.slotId = slotId;
        this.user = user;
        this.availability = availability;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getSlotId() { return slotId; }
    public void setSlotId(String slotId) { this.slotId = slotId; }

    public String getUser() { return user; }
    public void setUser(String user) { this.user = user; }

    public String getAvailability() { return availability; }
    public void setAvailability(String availability) { this.availability = availability; }
}