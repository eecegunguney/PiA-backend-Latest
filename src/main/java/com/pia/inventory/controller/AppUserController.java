package com.pia.inventory.controller;

import com.pia.inventory.dto.request.AppUserRequest;
import com.pia.inventory.dto.response.AppUserResponse;
import com.pia.inventory.service.AppUserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class AppUserController {

    private final AppUserService appUserService;

    public AppUserController(AppUserService appUserService) {
        this.appUserService = appUserService;
    }

    @GetMapping
    public ResponseEntity<List<AppUserResponse>> getAll() {
        return ResponseEntity.ok(appUserService.getAll());
    }

    @GetMapping("/{userId}")
    public ResponseEntity<AppUserResponse> getById(@PathVariable Long userId) {
        return ResponseEntity.ok(appUserService.getById(userId));
    }

    @PostMapping
    public ResponseEntity<AppUserResponse> create(@Valid @RequestBody AppUserRequest request) {
        return ResponseEntity.ok(appUserService.create(request));
    }

    @PutMapping("/{userId}")
    public ResponseEntity<AppUserResponse> update(@PathVariable Long userId, @Valid @RequestBody AppUserRequest request) {
        return ResponseEntity.ok(appUserService.update(userId, request));
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> delete(@PathVariable Long userId) {
        appUserService.delete(userId);
        return ResponseEntity.noContent().build();
    }
}
