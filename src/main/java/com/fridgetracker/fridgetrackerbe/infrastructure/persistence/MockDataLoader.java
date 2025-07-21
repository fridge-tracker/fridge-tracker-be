package com.fridgetracker.fridgetrackerbe.infrastructure.persistence;

import com.fridgetracker.fridgetrackerbe.good.Good;
import com.fridgetracker.fridgetrackerbe.infrastructure.persistence.good.GoodJpaRepository;
import com.fridgetracker.fridgetrackerbe.infrastructure.persistence.user.UserJpaRepository;
import com.fridgetracker.fridgetrackerbe.user.AppUser;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;

@Component
@Profile("dev")
@Slf4j
@RequiredArgsConstructor
class MockDataLoader {
    private final UserJpaRepository userRepository;
    private final GoodJpaRepository goodRepository;

    @PostConstruct
    @Transactional
    public void populateDatabase() {
        if(userRepository.count() > 0) {
            log.info("Database already populated.");
            return;
        }
        log.info("Populating database with mock data.");
        var user = AppUser.builder().id("d5c17a0f-91ef-468d-8f08-825fb1cf88e2")
                .email("john_doe@fridgetracker.com")
                .firstName("John")
                .lastName("Doe")
                .build();

        var persistedUser = userRepository.save(user);
        log.info("Created user with id: {}", persistedUser.getId());
        createGoods(persistedUser);

    }

    private void createGoods(AppUser user) {
        var today = LocalDateTime.now();
        var goods = new ArrayList<Good>();
        var freshMilk = Good.builder()
                .name("Fresh Milk")
                .description("Organic Milk")
                .timeStored(today)
                .bestBeforeDate(today.toLocalDate().plusDays(3))
                .user(user)
                .build();
        goods.add(freshMilk);
        var freshEggs = Good.builder()
                .name("Fresh Eggs")
                .description("Organic Eggs")
                .timeStored(today.minusDays(1))
                .bestBeforeDate(today.toLocalDate().plusDays(5))
                .user(user)
                .build();
        goods.add(freshEggs);
        var nearExpiryPizza = Good.builder()
                .name("Pizza")
                .description("Leftover Pizza")
                .timeStored(today)
                .bestBeforeDate(today.toLocalDate())
                .user(user)
                .build();
        goods.add(nearExpiryPizza);
        var expiredTuna = Good.builder()
                .name("Tuna")
                .description("Can Of Tuna")
                .timeStored(today.minusDays(10))
                .bestBeforeDate(today.toLocalDate().minusDays(5))
                .user(user)
                .build();
        goods.add(expiredTuna);
        goodRepository.saveAll(goods);
        log.info("Created {} goods for user with id: {}", goods.size(), user.getId());

    }
}
