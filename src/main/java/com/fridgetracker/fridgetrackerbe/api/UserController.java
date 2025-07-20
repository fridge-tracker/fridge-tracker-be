package com.fridgetracker.fridgetrackerbe.api;

import com.fridgetracker.fridgetrackerbe.api.mapper.UserRegistrationMapper;
import com.fridgetracker.fridgetrackerbe.api.request.UserRegistrationRequest;
import com.fridgetracker.fridgetrackerbe.user.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping(path = "/v1/users")
@RestController
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final UserRegistrationMapper userRegistrationMapper;

    @PostMapping(path = "/register")
    public ResponseEntity<Void> registerUser(@Valid @RequestBody UserRegistrationRequest request) {
        var command = userRegistrationMapper.map(request);
        userService.register(command);
        return ResponseEntity.noContent().build();
    }
}
