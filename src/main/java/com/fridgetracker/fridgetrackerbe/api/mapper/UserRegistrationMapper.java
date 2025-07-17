package com.fridgetracker.fridgetrackerbe.api.mapper;

import com.fridgetracker.fridgetrackerbe.api.request.UserRegistrationRequest;
import com.fridgetracker.fridgetrackerbe.user.model.UserRegistration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserRegistrationMapper {

    @Mapping(target = "userId", ignore = true)
    UserRegistration map(UserRegistrationRequest request);
}
