package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.OffsetDateTime;
import javax.validation.Valid;
import javax.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import javax.annotation.Generated;

/**
 * MeetingVoteSummary
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-23T14:39:07.771187369+01:00[Europe/Vienna]", comments = "Generator version: 7.6.0")
public class MeetingVoteSummary {
  
  private String slotId;

  private Integer yesVotes;

  private Integer noVotes;

  private Integer maybeVotes;
  

  public MeetingVoteSummary() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public MeetingVoteSummary(String slotId, Integer yesVotes, Integer noVotes, Integer maybeVotes) {
    this.slotId = slotId;
    this.yesVotes = yesVotes;
    this.noVotes = noVotes;
    this.maybeVotes = maybeVotes;
  }

  public MeetingVoteSummary slotId(String slotId) {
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

  public MeetingVoteSummary yesVotes(Integer yesVotes) {
    this.yesVotes = yesVotes;
    return this;
  }

  /**
   * Get yesVotes
   * @return yesVotes
  */
  @NotNull 
  @Schema(name = "yesVotes", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("yesVotes")
  public Integer getYesVotes() {
    return yesVotes;
  }

  public void setYesVotes(Integer yesVotes) {
    this.yesVotes = yesVotes;
  }

  public MeetingVoteSummary noVotes(Integer noVotes) {
    this.noVotes = noVotes;
    return this;
  }

  /**
   * Get noVotes
   * @return noVotes
  */
  @NotNull 
  @Schema(name = "noVotes", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("noVotes")
  public Integer getNoVotes() {
    return noVotes;
  }

  public void setNoVotes(Integer noVotes) {
    this.noVotes = noVotes;
  }

  public MeetingVoteSummary maybeVotes(Integer maybeVotes) {
    this.maybeVotes = maybeVotes;
    return this;
  }

  /**
   * Get maybeVotes
   * @return maybeVotes
  */
  @NotNull 
  @Schema(name = "maybeVotes", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("maybeVotes")
  public Integer getMaybeVotes() {
    return maybeVotes;
  }

  public void setMaybeVotes(Integer maybeVotes) {
    this.maybeVotes = maybeVotes;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MeetingVoteSummary meetingVoteSummary = (MeetingVoteSummary) o;
    return Objects.equals(this.slotId, meetingVoteSummary.slotId) &&
        Objects.equals(this.yesVotes, meetingVoteSummary.yesVotes) &&
        Objects.equals(this.noVotes, meetingVoteSummary.noVotes) &&
        Objects.equals(this.maybeVotes, meetingVoteSummary.maybeVotes);
  }

  @Override
  public int hashCode() {
    return Objects.hash(slotId, yesVotes, noVotes, maybeVotes);
  }
@GetMapping("/meetings/{meetingId}/summary")
public ResponseEntity<MeetingVoteSummary> getMeetingVoteSummary(@PathVariable String meetingId) {
    MeetingVoteSummary summary = new MeetingVoteSummary();
    summary.setSlotId(meetingId);   // just using meetingId as slotId for example
    summary.setYesVotes(3);
    summary.setNoVotes(1);
    summary.setMaybeVotes(2);

    return ResponseEntity.ok(summary); // returns HTTP 200 OK
}

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MeetingVoteSummary {\n");
    sb.append("    slotId: ").append(toIndentedString(slotId)).append("\n");
    sb.append("    yesVotes: ").append(toIndentedString(yesVotes)).append("\n");
    sb.append("    noVotes: ").append(toIndentedString(noVotes)).append("\n");
    sb.append("    maybeVotes: ").append(toIndentedString(maybeVotes)).append("\n");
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

