package com.fridgetracker.fridgetrackerbe.api.mapper;

import com.fridgetracker.fridgetrackerbe.api.request.GoodRequest;
import com.fridgetracker.fridgetrackerbe.good.model.AddGood;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AddGoodMapper {

    AddGood map(GoodRequest request);
}
