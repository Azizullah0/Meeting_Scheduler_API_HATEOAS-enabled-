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
 * A user&#39;s vote on a time slot
 */

@Schema(name = "Vote", description = "A user's vote on a time slot")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-23T14:39:07.771187369+01:00[Europe/Vienna]", comments = "Generator version: 7.6.0")
public class Vote {
  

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

  public Vote() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public Vote(String user, String slotId, AvailabilityEnum availability) {
    this.user = user;
    this.slotId = slotId;
    this.availability = availability;
  }

  public Vote user(String user) {
    this.user = user;
    return this;
  }

  /**
   * Get user
   * @return user
  */
  @NotNull 
  @Schema(name = "user", example = "Alice", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("user")
  public String getUser() {
    return user;
  }

  public void setUser(String user) {
    this.user = user;
  }

  public Vote slotId(String slotId) {
    this.slotId = slotId;
    return this;
  }

  /**
   * Get slotId
   * @return slotId
  */
  @NotNull 
  @Schema(name = "slotId", example = "slot1", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("slotId")
  public String getSlotId() {
    return slotId;
  }

  public void setSlotId(String slotId) {
    this.slotId = slotId;
  }

  public Vote availability(AvailabilityEnum availability) {
    this.availability = availability;
    return this;
  }

  /**
   * Get availability
   * @return availability
  */
  @NotNull 
  @Schema(name = "availability", example = "true", requiredMode = Schema.RequiredMode.REQUIRED)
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
    Vote vote = (Vote) o;
    return Objects.equals(this.user, vote.user) &&
        Objects.equals(this.slotId, vote.slotId) &&
        Objects.equals(this.availability, vote.availability);
  }

  @Override
  public int hashCode() {
    return Objects.hash(user, slotId, availability);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Vote {\n");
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

