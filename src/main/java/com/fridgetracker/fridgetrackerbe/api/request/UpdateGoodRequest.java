package com.fridgetracker.fridgetrackerbe.api.request;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record UpdateGoodRequest(@NotBlank @Size(max = 40, message = "{jakarta.validation.constraints.Size.message.goodName}")
                                String name,
                                @NotBlank @Size(max = 50, message = "{jakarta.validation.constraints.Size.message.goodDescription}")
                                String description,
                                @JsonDeserialize(using = LocalDateDeserializer.class) @NotNull @PastOrPresent(message = "{jakarta.validation.constraints.PastOrPresent.message.timeStored}")
                                LocalDateTime timeStored,
                                @JsonDeserialize(using = LocalDateTimeDeserializer.class) @NotNull @FutureOrPresent(message = "{jakarta.validation.constraints.FutureOrPresent.message.bestBeforeDate}")
                                LocalDate bestBeforeDate) {
}
