package com.fridgetracker.fridgetrackerbe.good.port;

import com.fridgetracker.fridgetrackerbe.good.Good;
import com.fridgetracker.fridgetrackerbe.good.model.FindGoodsOverview;
import com.fridgetracker.fridgetrackerbe.good.model.GoodDTO;
import com.fridgetracker.fridgetrackerbe.shared.PageDTO;

import java.util.Optional;

public interface GoodRepository {

    /**
     * Persists the provided {@link Good} entity in the database.
     *
     * @param good the {@link Good} entity to be saved.
     * @return the saved {@link Good} entity.
     */
    Good save(Good good);

    /**
     * Fetches a {@link Good} entity by its unique identifier.
     *
     * @param id the unique identifier of the good to be retrieved.
     * @return an {@link Optional} containing the {@link Good} entity if found, or an empty {@link Optional} if not found.
     */
    Optional<Good> findById(String id);

    /**
     * Fetches a paginated list of goods associated with a specific user.
     *
     * @param command an instance of {@link FindGoodsOverview} containing the user ID,
     *                page number, and page size for pagination.
     * @return a {@link PageDTO} object containing a list of {@link GoodDTO} objects
     *         and pagination details.
     */
    PageDTO<GoodDTO> findGoodsOverview(FindGoodsOverview command);

    /**
     * Removes a good from the system based on its unique identifier.
     *
     * @param id the unique identifier of the good to be removed.
     */
    void remove(String id);
}
