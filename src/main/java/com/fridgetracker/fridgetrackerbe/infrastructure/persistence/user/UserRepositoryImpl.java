package com.fridgetracker.fridgetrackerbe.infrastructure.persistence.user;

import com.fridgetracker.fridgetrackerbe.user.AppUser;
import com.fridgetracker.fridgetrackerbe.user.port.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor(access = AccessLevel.PACKAGE)
class UserRepositoryImpl implements UserRepository {
    private final UserJpaRepository userJpaRepository;

    @Override
    public AppUser save(AppUser appUser) {
        return userJpaRepository.save(appUser);
    }

    @Override
    public AppUser findByReference(String id) {
        return userJpaRepository.getReferenceById(id);
    }
}
