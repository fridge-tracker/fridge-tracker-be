package com.fridgetracker.fridgetrackerbe.api.mapper;

import com.fridgetracker.fridgetrackerbe.api.request.GoodRequest;
import com.fridgetracker.fridgetrackerbe.good.model.UpdateGood;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UpdateGoodMapper {

    @Mapping(target = "id", source = "id")
    UpdateGood map(GoodRequest request, String id);
}
