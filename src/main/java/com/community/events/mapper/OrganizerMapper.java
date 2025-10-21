package com.community.events.mapper;

import com.community.events.dto.organizer.OrganizerReadDto;
import com.community.events.entities.Organizer;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrganizerMapper {
    Organizer toEntity(OrganizerReadDto organizerReadDto);

    OrganizerReadDto toDto(Organizer organizer);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Organizer partialUpdate(OrganizerReadDto organizerReadDto, @MappingTarget Organizer organizer);
}