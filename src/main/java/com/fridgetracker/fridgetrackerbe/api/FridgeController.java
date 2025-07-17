package com.fridgetracker.fridgetrackerbe.api;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/v1/fridges")
public class FridgeController {

    @GetMapping
    @PreAuthorize("hasRole('ROLE_DOG')")
    public ResponseEntity<String> getFridges() {
        return ResponseEntity.ok("THE FRIDGE");
    }
}
