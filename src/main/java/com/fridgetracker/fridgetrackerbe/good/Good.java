package com.fridgetracker.fridgetrackerbe.good;

import com.fridgetracker.fridgetrackerbe.good.model.GoodStatus;
import com.fridgetracker.fridgetrackerbe.shared.BaseEntity;
import com.fridgetracker.fridgetrackerbe.user.AppUser;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
        if(isExpired(today))
            return GoodStatus.EXPIRED;
        if(isExpiringSoon(today))
            return GoodStatus.NEAR_EXPIRY;
        return GoodStatus.FRESH;
    }

    private boolean isExpired(LocalDate today) {
        return bestBeforeDate.isBefore(today);
    }

    private boolean isExpiringSoon(LocalDate today) {
        return bestBeforeDate.minusDays(1).isEqual(today) || bestBeforeDate.isEqual(today);
    }

}
