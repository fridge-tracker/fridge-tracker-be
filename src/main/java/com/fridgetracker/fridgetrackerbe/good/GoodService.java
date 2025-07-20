package com.fridgetracker.fridgetrackerbe.good;

import com.fridgetracker.fridgetrackerbe.good.model.AddGood;
import com.fridgetracker.fridgetrackerbe.good.model.FindGoodsOverview;
import com.fridgetracker.fridgetrackerbe.good.model.GoodDTO;
import com.fridgetracker.fridgetrackerbe.good.model.UpdateGood;
import com.fridgetracker.fridgetrackerbe.shared.PageDTO;

public interface GoodService {
    /**
     * Adds a new good to the system.
     * The good is described by the provided {@code AddGood} command, which includes details
     * such as the name, description, time it was stored, and its best-before date.
     *
     * @param command the command containing details about the good to be added
     */
    void addGood(AddGood command);

    /**
     * Removes a good from the system using its unique identifier.
     *
     * @param id the unique identifier of the good to be removed
     */
    void removeGood(String id);

    /**
     * Updates the details of an existing good in the system.
     * The updated information is provided by the {@code UpdateGood} command.
     *
     * @param command the command containing the updated details of the good
     */
    void updateGood(UpdateGood command);

    /**
     * Finds and retrieves goods associated with a specific user based on the provided criteria.
     *
     * @param command the command containing the user ID and pagination details (page and size)
     * @return a PageDTO containing a list of GoodDTO objects and pagination information
     */
    PageDTO<GoodDTO> finGoodsOverview(FindGoodsOverview command);

}
