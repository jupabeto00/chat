package com.ws.chat.infrastructure.driving.mapper;

import com.ws.chat.domain.model.MessageIn;
import com.ws.chat.infrastructure.driving.model.MessageTemplate;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface MessageMapper {
	MessageIn toDomain(MessageTemplate messageTemplate);
}
