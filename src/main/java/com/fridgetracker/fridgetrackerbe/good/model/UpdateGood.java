package com.fridgetracker.fridgetrackerbe.good.model;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.StringJoiner;

public record UpdateGood(String id, String name, String description, LocalDate bestBeforeDate, LocalDateTime timeStored) {

    @Override
    public String toString() {
        return new StringJoiner(", ", UpdateGood.class.getSimpleName() + "[", "]")
                .add("userId='" + id + "'")
                .add("name='" + name + "'")
                .add("description='" + description + "'")
                .add("bestBeforeDate=" + bestBeforeDate)
                .add("timeStored=" + timeStored)
                .toString();
    }
}
