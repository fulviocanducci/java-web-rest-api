package com.fulvio.web.api.mapper;

import com.fulvio.web.api.dto.credit.CreditRequest;
import com.fulvio.web.api.entity.Credit;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CreditMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Credit toEntity(CreditRequest request);
}