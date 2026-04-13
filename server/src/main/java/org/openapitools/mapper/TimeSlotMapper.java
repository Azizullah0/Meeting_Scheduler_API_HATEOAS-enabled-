package org.openapitools.mapper;

import org.springframework.stereotype.Component;
import org.openapitools.domain.TimeSlotDomain;
import org.openapitools.model.TimeSlot;

@Component
public class TimeSlotMapper {

    public TimeSlot toDto(TimeSlotDomain domain) {
        if (domain == null) return null;
        TimeSlot dto = new TimeSlot();
        dto.setId(domain.getId());
        dto.setStartTime(domain.getStartTime());
        dto.setEndTime(domain.getEndTime());
        return dto;
    }

    public TimeSlotDomain toDomain(TimeSlot dto) {
        if (dto == null) return null;
        TimeSlotDomain domain = new TimeSlotDomain();
        domain.setId(dto.getId());
        domain.setStartTime(dto.getStartTime());
        domain.setEndTime(dto.getEndTime());
        return domain;
    }
}