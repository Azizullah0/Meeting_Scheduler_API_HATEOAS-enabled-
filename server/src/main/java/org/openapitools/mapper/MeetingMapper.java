package org.openapitools.mapper;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import org.openapitools.domain.MeetingDomain;
import org.openapitools.domain.TimeSlotDomain;
import org.openapitools.model.Meeting;
import org.openapitools.model.TimeSlot;

@Component
public class MeetingMapper {

    @Autowired
    private TimeSlotMapper timeSlotMapper;

    public Meeting toDto(MeetingDomain domain) {
        if (domain == null) return null;

        Meeting dto = new Meeting();
        dto.setId(domain.getId());
        dto.setTitle(domain.getTitle());

        if (domain.getSlots() != null && !domain.getSlots().isEmpty()) {
            List<TimeSlot> slots = new ArrayList<>(domain.getSlots().size());
            for (TimeSlotDomain s : domain.getSlots()) {
                slots.add(timeSlotMapper.toDto(s));
            }
            dto.setSlots(slots);
        }

        // generated Meeting DTO does not include votes -> skip mapping votes

        return dto;
    }

    public MeetingDomain toDomain(Meeting dto) {
        if (dto == null) return null;
        MeetingDomain domain = new MeetingDomain();
        domain.setId(dto.getId());
        domain.setTitle(dto.getTitle());

        if (dto.getSlots() != null) {
            for (TimeSlot ts : dto.getSlots()) {
                domain.getSlots().add(timeSlotMapper.toDomain(ts));
            }
        }

        // no votes mapping because DTO doesn't have votes
        return domain;
    }
}