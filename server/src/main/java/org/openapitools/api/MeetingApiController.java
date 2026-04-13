package org.openapitools.api;

import org.openapitools.domain.MeetingDomain;
import org.openapitools.domain.TimeSlotDomain;
import org.openapitools.domain.VoteDomain;
import org.openapitools.mapper.MeetingMapper;
import org.openapitools.mapper.TimeSlotMapper;
import org.openapitools.mapper.VoteMapper;
import org.openapitools.model.Meeting;
import org.openapitools.model.MeetingCreate;
import org.openapitools.model.MeetingVoteSummary;
import org.openapitools.model.TimeSlot;
import org.openapitools.model.TimeSlotCreate;
import org.openapitools.model.Vote;
import org.openapitools.model.VoteCreate;
import org.openapitools.service.MeetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import javax.annotation.Generated;
import javax.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Generated(value = "hand-written", date = "2025-12-30T00:00:00Z")
@RestController
public class MeetingApiController implements MeetingsApi {

    private final NativeWebRequest request;

    @Autowired private MeetingService meetingService;
    @Autowired private MeetingMapper meetingMapper;
    @Autowired private TimeSlotMapper timeSlotMapper;
    @Autowired private VoteMapper voteMapper;

    @Autowired
    public MeetingApiController(NativeWebRequest request) {
        this.request = request;
    }

    @Override
    public Optional<NativeWebRequest> getRequest() {
        return Optional.ofNullable(request);
    }

    @Override
    public ResponseEntity<Meeting> createMeeting(@Valid @RequestBody MeetingCreate meetingCreate) {
        MeetingDomain created = meetingService.createMeeting(meetingCreate);
        Meeting dto = meetingMapper.toDto(created);
        addMeetingLinks(dto);

        URI selfUri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(dto.getId())
                .toUri();

        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(selfUri);
        headers.add(HttpHeaders.LINK, "<" + selfUri + ">; rel=\"self\"");
        headers.add(HttpHeaders.LINK, "<" + selfUri + "/slots>; rel=\"slots\"");
        headers.add(HttpHeaders.LINK, "<" + selfUri + "/votes>; rel=\"votes\"");
        headers.add(HttpHeaders.LINK, "<" + selfUri + "/summary>; rel=\"summary\"");

        return new ResponseEntity<>(dto, headers, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<List<Meeting>> listMeetings() {
        List<Meeting> dtos = meetingService.listMeetings().stream()
                .map(meetingMapper::toDto)
                .peek(this::addMeetingLinks)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @Override
    public ResponseEntity<TimeSlot> addTimeSlot(String meetingId, @Valid TimeSlotCreate timeSlotCreate) {
        if (meetingService.getMeeting(meetingId).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        TimeSlotDomain created = meetingService.addTimeSlot(meetingId, timeSlotCreate);
        TimeSlot dto = timeSlotMapper.toDto(created);

        URI slotUri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{slotId}")
                .buildAndExpand(meetingId, dto.getId())
                .toUri();

        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(slotUri);
        headers.add(HttpHeaders.LINK, "<" + slotUri + ">; rel=\"self\"");
        headers.add(HttpHeaders.LINK, "<" +
                ServletUriComponentsBuilder.fromCurrentContextPath()
                        .path("/meetings/{id}")
                        .buildAndExpand(meetingId)
                        .toUriString() + ">; rel=\"meeting\"");

        return new ResponseEntity<>(dto, headers, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<Void> removeAllTimeSlots(String meetingId) {
        if (meetingService.getMeeting(meetingId).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        meetingService.removeAllTimeSlots(meetingId);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<List<Vote>> submitVote(String meetingId, @Valid @RequestBody List<@Valid VoteCreate> voteCreate) {
        if (meetingService.getMeeting(meetingId).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        List<VoteDomain> added = meetingService.submitVotes(meetingId, voteCreate);
        List<Vote> dtos = added.stream()
                .map(voteMapper::toDto)
                .collect(Collectors.toList());

        return ResponseEntity.status(HttpStatus.CREATED).body(dtos);
    }

    @Override
    public ResponseEntity<MeetingVoteSummary> getMeetingVoteSummary(String meetingId) {
        if (meetingService.getMeeting(meetingId).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        List<MeetingVoteSummary> summaries = meetingService.getMeetingVoteSummaries(meetingId);
        int yes = summaries.stream().mapToInt(s -> Optional.ofNullable(s.getYesVotes()).orElse(0)).sum();
        int no = summaries.stream().mapToInt(s -> Optional.ofNullable(s.getNoVotes()).orElse(0)).sum();
        int maybe = summaries.stream().mapToInt(s -> Optional.ofNullable(s.getMaybeVotes()).orElse(0)).sum();

        MeetingVoteSummary aggregated = new MeetingVoteSummary();
        aggregated.setSlotId("aggregated");
        aggregated.setYesVotes(yes);
        aggregated.setNoVotes(no);
        aggregated.setMaybeVotes(maybe);

        return ResponseEntity.ok(aggregated);
    }

    private void addMeetingLinks(Meeting meeting) {
        if (meeting == null || meeting.getId() == null) return;
        String base = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/meetings/{id}")
                .buildAndExpand(meeting.getId())
                .toUriString();
        meeting.addLink("self", base);
        meeting.addLink("slots", base + "/slots");
        meeting.addLink("votes", base + "/votes");
        meeting.addLink("summary", base + "/summary");
    }
}
