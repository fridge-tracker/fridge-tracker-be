package com.fridgetracker.fridgetrackerbe.shared;

import com.fridgetracker.fridgetrackerbe.good.model.GoodStatus;
import org.springframework.stereotype.Component;

@Component
public class GoodStatusPresentation {
    public String getMessageCode(GoodStatus status) {
        return switch (status) {
            case FRESH -> "good.status.fresh";
            case EXPIRED -> "good.status.expired";
            case NEAR_EXPIRY -> "good.status.near_expiry";
        };
    }
}

