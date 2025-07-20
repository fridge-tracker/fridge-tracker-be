package com.fridgetracker.fridgetrackerbe.good;

import com.fridgetracker.fridgetrackerbe.good.model.GoodStatus;
import com.fridgetracker.fridgetrackerbe.shared.BaseEntity;
import com.fridgetracker.fridgetrackerbe.user.AppUser;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table( name = "good")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Good extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "best_before_date", nullable = false)
    private LocalDate bestBeforeDate;

    @Column(name = "time_stored", nullable = false)
    private LocalDateTime timeStored;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private AppUser user;

    public GoodStatus getStatus(LocalDate today) {
        if(isExpiringSoon(today))
            return GoodStatus.NEAR_EXPIRY;
        if(isExpired(today))
            return GoodStatus.EXPIRED;
        return GoodStatus.FRESH;
    }

    private boolean isExpired(LocalDate today) {
        return bestBeforeDate.isBefore(today);
    }

    private boolean isExpiringSoon(LocalDate today) {
        return bestBeforeDate.minusDays(1).isEqual(today);
    }

}
