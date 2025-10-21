package com.community.events.mapper;

import com.community.events.dto.participant.ParticipantReadDto;
import com.community.events.entities.Participant;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface ParticipantMapper {
    Participant toEntity(ParticipantReadDto participantReadDto);

    ParticipantReadDto toDto(Participant participant);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Participant partialUpdate(ParticipantReadDto participantReadDto, @MappingTarget Participant participant);
}