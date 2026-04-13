package org.openapitools.mapper;

import org.springframework.stereotype.Component;
import org.openapitools.domain.VoteDomain;
import org.openapitools.model.Vote;

@Component
public class VoteMapper {

    public Vote toDto(VoteDomain domain) {
        if (domain == null) return null;
        Vote dto = new Vote();
        dto.setSlotId(domain.getSlotId());
        dto.setUser(domain.getUser());
        if (domain.getAvailability() != null) {
            try {
                dto.setAvailability(Vote.AvailabilityEnum.fromValue(domain.getAvailability()));
            } catch (IllegalArgumentException ex) {
                dto.setAvailability(null);
            }
        }
        return dto;
    }

    public VoteDomain toDomain(Vote dto) {
        if (dto == null) return null;
        VoteDomain domain = new VoteDomain();
        // DTO has no id; generate domain id
        domain.setId(java.util.UUID.randomUUID().toString());
        domain.setSlotId(dto.getSlotId());
        domain.setUser(dto.getUser());
        domain.setAvailability(dto.getAvailability() != null ? dto.getAvailability().getValue() : null);
        return domain;
    }
}