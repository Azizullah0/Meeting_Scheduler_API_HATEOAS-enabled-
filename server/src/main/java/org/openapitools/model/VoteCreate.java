package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import javax.validation.Valid;
import javax.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import javax.annotation.Generated;

/**
 * Data required to submit a vote
 */

@Schema(name = "VoteCreate", description = "Data required to submit a vote")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-23T14:39:07.771187369+01:00[Europe/Vienna]", comments = "Generator version: 7.6.0")
public class VoteCreate {

  private String user;

  private String slotId;

  /**
   * Gets or Sets availability
   */
  public enum AvailabilityEnum {
    TRUE("true"),
    
    FALSE("false"),
    
    MAYBE("maybe");

    private String value;

    AvailabilityEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static AvailabilityEnum fromValue(String value) {
      for (AvailabilityEnum b : AvailabilityEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  private AvailabilityEnum availability;

  public VoteCreate() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public VoteCreate(String user, String slotId, AvailabilityEnum availability) {
    this.user = user;
    this.slotId = slotId;
    this.availability = availability;
  }

  public VoteCreate user(String user) {
    this.user = user;
    return this;
  }

  /**
   * Get user
   * @return user
  */
  @NotNull 
  @Schema(name = "user", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("user")
  public String getUser() {
    return user;
  }

  public void setUser(String user) {
    this.user = user;
  }

  public VoteCreate slotId(String slotId) {
    this.slotId = slotId;
    return this;
  }

  /**
   * Get slotId
   * @return slotId
  */
  @NotNull 
  @Schema(name = "slotId", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("slotId")
  public String getSlotId() {
    return slotId;
  }

  public void setSlotId(String slotId) {
    this.slotId = slotId;
  }

  public VoteCreate availability(AvailabilityEnum availability) {
    this.availability = availability;
    return this;
  }

  /**
   * Get availability
   * @return availability
  */
  @NotNull 
  @Schema(name = "availability", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("availability")
  public AvailabilityEnum getAvailability() {
    return availability;
  }

  public void setAvailability(AvailabilityEnum availability) {
    this.availability = availability;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    VoteCreate voteCreate = (VoteCreate) o;
    return Objects.equals(this.user, voteCreate.user) &&
        Objects.equals(this.slotId, voteCreate.slotId) &&
        Objects.equals(this.availability, voteCreate.availability);
  }

  @Override
  public int hashCode() {
    return Objects.hash(user, slotId, availability);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class VoteCreate {\n");
    sb.append("    user: ").append(toIndentedString(user)).append("\n");
    sb.append("    slotId: ").append(toIndentedString(slotId)).append("\n");
    sb.append("    availability: ").append(toIndentedString(availability)).append("\n");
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

