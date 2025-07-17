package com.fridgetracker.fridgetrackerbe.user;

import com.fridgetracker.fridgetrackerbe.user.model.UserRegistration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
interface UserMapper {

    @Mapping(target = "id", source = "userId")
    AppUser map(UserRegistration registration);
}
