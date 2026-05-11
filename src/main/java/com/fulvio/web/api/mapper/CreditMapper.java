package com.fulvio.web.api.mapper;

import com.fulvio.web.api.dto.credit.CreditRequest;
import com.fulvio.web.api.dto.credit.CreditResponse;
import com.fulvio.web.api.entity.Credit;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CreditMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Credit toEntity(CreditRequest request);

    CreditResponse toResponse(Credit credit);

    List<CreditResponse> toResponseList(List<Credit> credits);
}