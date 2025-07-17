package com.fridgetracker.fridgetrackerbe.user;

import com.fridgetracker.fridgetrackerbe.user.model.UserRegistration;
import com.fridgetracker.fridgetrackerbe.user.port.UserProvider;
import com.fridgetracker.fridgetrackerbe.user.port.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService {

    private final UserProvider userProvider;
    private final UserMapper mapper;
    private final UserRepository repository;

    @Override
    @Transactional
    public void register(UserRegistration command) {
        log.info("Registering new user with user registration command {}", command);
        var userId = registerIAMUser(command);
        command = command.withUserId(userId);
        var user = mapper.map(command);
        repository.save(user);
    }


    private String registerIAMUser(UserRegistration command) {
        return userProvider.registerUser(command.firstName(), command.lastName(), command.email(), command.password());
    }
}
