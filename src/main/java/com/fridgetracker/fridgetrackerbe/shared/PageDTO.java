package com.fridgetracker.fridgetrackerbe.shared;

import java.util.List;
import java.util.StringJoiner;

/**
 * This is a DTO used to return a page of data to the client.
 *
 * @param <T> The type of the content.
 */
public record PageDTO<T> (int page, int size, long totalPageNumber, long totalElements, List<T> content) {

    @Override
    public String toString() {
        return new StringJoiner(", ", PageDTO.class.getSimpleName() + "[", "]")
                .add("page=" + page)
                .add("size=" + size)
                .add("totalPageNumber=" + totalPageNumber)
                .add("totalElements=" + totalElements)
                .add("content=" + content)
                .toString();
    }
}
