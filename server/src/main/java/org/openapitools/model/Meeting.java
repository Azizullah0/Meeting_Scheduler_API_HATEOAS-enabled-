package org.openapitools.model;

import java.net.URI;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;

import org.openapitools.model.TimeSlot;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import javax.validation.Valid;
import javax.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import javax.annotation.Generated;

/**
 * A meeting with available time slots
 */

@Schema(name = "Meeting", description = "A meeting with available time slots")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-23T14:39:07.771187369+01:00[Europe/Vienna]", comments = "Generator version: 7.6.0")
public class Meeting {

  private String id;

  private String title;

  @Valid
  private List<@Valid TimeSlot> slots = new ArrayList<>();

  public Meeting() {
    super();
  }

  // store HATEOAS links
@JsonProperty("_links")
@Schema(name = "_links", description = "HATEOAS links")
private Map<String, Map<String, String>> links = new HashMap<>();

public Map<String, Map<String, String>> getLinks() {
    return links;
}

public void setLinks(Map<String, Map<String, String>> links) {
    this.links = links;
}

// convenience to add a single link
public void addLink(String rel, String href) {
    if (this.links == null) {
        this.links = new HashMap<>();
    }
    this.links.put(rel, Map.of("href", href));
}


  /**
   * Constructor with only required parameters
   */
  public Meeting(String id, String title) {
    this.id = id;
    this.title = title;
  }

  public Meeting id(String id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
  */
  @NotNull 
  @Schema(name = "id", example = "abc123", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("id")
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public Meeting title(String title) {
    this.title = title;
    return this;
  }

  /**
   * Get title
   * @return title
  */
  @NotNull 
  @Schema(name = "title", example = "Project Discussion", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("title")
  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public Meeting slots(List<@Valid TimeSlot> slots) {
    this.slots = slots;
    return this;
  }

  public Meeting addSlotsItem(TimeSlot slotsItem) {
    if (this.slots == null) {
      this.slots = new ArrayList<>();
    }
    this.slots.add(slotsItem);
    return this;
  }

  /**
   * Get slots
   * @return slots
  */
  @Valid 
  @Schema(name = "slots", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("slots")
  public List<@Valid TimeSlot> getSlots() {
    return slots;
  }

  public void setSlots(List<@Valid TimeSlot> slots) {
    this.slots = slots;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Meeting meeting = (Meeting) o;
    return Objects.equals(this.id, meeting.id) &&
        Objects.equals(this.title, meeting.title) &&
        Objects.equals(this.slots, meeting.slots);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, title, slots);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Meeting {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    slots: ").append(toIndentedString(slots)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

