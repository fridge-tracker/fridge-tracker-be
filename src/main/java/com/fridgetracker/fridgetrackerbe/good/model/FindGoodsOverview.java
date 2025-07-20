package com.fridgetracker.fridgetrackerbe.good.model;

import lombok.Builder;

import java.time.LocalDate;
import java.util.StringJoiner;

@Builder
public record FindGoodsOverview(String userId, Integer page, Integer size, LocalDate currentDate) {

    public FindGoodsOverview withUserIdAndCurrentDate(String id, LocalDate currentDate) {
        return FindGoodsOverview.builder()
                .userId(id)
                .currentDate(currentDate)
                .page(page)
                .size(size)
                .build();
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", FindGoodsOverview.class.getSimpleName() + "[", "]")
                .add("userId='" + userId + "'")
                .add("page=" + page)
                .add("size=" + size)
                .toString();
    }
}
