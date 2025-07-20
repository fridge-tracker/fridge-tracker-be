package com.fridgetracker.fridgetrackerbe.api.request;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record UpdateGoodRequest(@NotBlank @Size(max = 40, message = "{jakarta.validation.constraints.Size.message.goodName}")
                                String name,
                                @NotBlank @Size(max = 50, message = "{jakarta.validation.constraints.Size.message.goodDescription}")
                                String description,
                                @JsonDeserialize(using = LocalDateDeserializer.class) @NotNull @PastOrPresent(message = "{jakarta.validation.constraints.PastOrPresent.message.timeStored}")
                                LocalDateTime timeStored,
                                @JsonDeserialize(using = LocalDateTimeDeserializer.class) @NotNull @Future(message = "{jakarta.validation.constraints.Future.message.bestBeforeDate}")
                                LocalDate bestBeforeDate) {
}
