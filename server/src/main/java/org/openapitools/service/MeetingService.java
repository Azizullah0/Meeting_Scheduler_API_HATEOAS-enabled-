package org.openapitools.service;

import org.openapitools.domain.MeetingDomain;
import org.openapitools.domain.TimeSlotDomain;
import org.openapitools.domain.VoteDomain;
import org.openapitools.model.MeetingCreate;
import org.openapitools.model.TimeSlotCreate;
import org.openapitools.model.VoteCreate;
import org.openapitools.model.MeetingVoteSummary;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
public class MeetingService {

    private final Map<String, MeetingDomain> store = new ConcurrentHashMap<>();

    public MeetingDomain createMeeting(MeetingCreate create) {
        String id = UUID.randomUUID().toString();
        MeetingDomain m = new MeetingDomain(id, create.getTitle());
        store.put(id, m);
        return m;
    }

    public List<MeetingDomain> listMeetings() {
        return new ArrayList<>(store.values());
    }

    public Optional<MeetingDomain> getMeeting(String id) {
        return Optional.ofNullable(store.get(id));
    }

    
    public TimeSlotDomain addTimeSlot(String meetingId, TimeSlotCreate create) {
        MeetingDomain m = store.get(meetingId);
        if (m == null) return null;
        String slotId = UUID.randomUUID().toString();
        TimeSlotDomain ts = new TimeSlotDomain(slotId, create.getStartTime(), create.getEndTime());
        m.getSlots().add(ts);
        return ts;
    }

  
    public void removeAllTimeSlots(String meetingId) {
        MeetingDomain m = store.get(meetingId);
        if (m != null) {
            m.getSlots().clear();
        }
    }

    public List<VoteDomain> submitVotes(String meetingId, List<VoteCreate> voteCreates) {
        MeetingDomain m = store.get(meetingId);
        if (m == null) return Collections.emptyList();

        List<VoteDomain> added = new ArrayList<>();

        for (VoteCreate vc : voteCreates) {
           
            String slotId = vc.getSlotId();
            boolean slotExists = m.getSlots().stream().anyMatch(s -> s.getId().equals(slotId));
            if (!slotExists) {
                
                continue;
            }

            // remove any existing vote by same user for the same slot (replace semantics)
            m.getVotes().removeIf(v -> Objects.equals(v.getSlotId(), slotId) && Objects.equals(v.getUser(), vc.getUser()));

            String voteId = UUID.randomUUID().toString();
            String availability = vc.getAvailability() == null ? null : vc.getAvailability().getValue();
            VoteDomain vd = new VoteDomain(voteId, slotId, vc.getUser(), availability);
            m.getVotes().add(vd);
            added.add(vd);
        }

        return added;
    }

    
    public List<MeetingVoteSummary> getMeetingVoteSummaries(String meetingId) {
        MeetingDomain m = store.get(meetingId);
        if (m == null) return Collections.emptyList();

        
        Map<String, int[]> counts = new LinkedHashMap<>(); 
        for (TimeSlotDomain ts : m.getSlots()) {
            counts.put(ts.getId(), new int[]{0,0,0});
        }

        // count votes
        for (VoteDomain v : m.getVotes()) {
            int[] arr = counts.computeIfAbsent(v.getSlotId(), k -> new int[]{0,0,0});
            String a = v.getAvailability();
            if (a == null) continue;
            switch (a.toLowerCase(Locale.ROOT)) {
                case "true":
                    arr[0]++;
                    break;
                case "false":
                    arr[1]++;
                    break;
                case "maybe":
                    arr[2]++;
                    break;
                default:
                   
            }
        }

        // build DTO summaries
        return counts.entrySet().stream()
                .map(e -> new MeetingVoteSummary(e.getKey(), e.getValue()[0], e.getValue()[1], e.getValue()[2]))
                .collect(Collectors.toList());
    }

 
    public void clearAll() {
        store.clear();
    }

}