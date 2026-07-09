package com.pia.inventory.service;

import com.pia.inventory.dto.request.AppUserRequest;
import com.pia.inventory.dto.request.LoginRequest;
import com.pia.inventory.dto.response.AppUserResponse;
import com.pia.inventory.entity.AppUser;
import com.pia.inventory.exception.InvalidCredentialsException;
import com.pia.inventory.exception.ResourceNotFoundException;
import com.pia.inventory.repository.AppUserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppUserService {

    private final AppUserRepository appUserRepository;

    public AppUserService(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

    public List<AppUserResponse> getAll() {
        return appUserRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public AppUserResponse getById(Long userId) {
        return toResponse(findEntity(userId));
    }

    public AppUserResponse create(AppUserRequest request) {
        AppUser appUser = new AppUser();
        applyRequest(appUser, request);
        return toResponse(appUserRepository.save(appUser));
    }

    public AppUserResponse update(Long userId, AppUserRequest request) {
        AppUser appUser = findEntity(userId);
        applyRequest(appUser, request);
        return toResponse(appUserRepository.save(appUser));
    }

    public void delete(Long userId) {
        appUserRepository.delete(findEntity(userId));
    }

    public AppUserResponse login(LoginRequest request) {
        AppUser appUser = appUserRepository.findByUsername(request.username())
                .orElseThrow(() -> new InvalidCredentialsException("Kullanıcı adı veya şifre hatalı"));

        if (!appUser.getPasswordHash().equals(request.password())) {
            throw new InvalidCredentialsException("Kullanıcı adı veya şifre hatalı");
        }

        return toResponse(appUser);
    }

    private AppUser findEntity(Long userId) {
        return appUserRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Kullanıcı bulunamadı: " + userId));
    }

    private void applyRequest(AppUser appUser, AppUserRequest request) {
        appUser.setFirstName(request.firstName());
        appUser.setLastName(request.lastName());
        appUser.setEmail(request.email());
        appUser.setUsername(request.username());
        appUser.setPasswordHash(request.password());
        appUser.setRole(request.role());
    }

    private AppUserResponse toResponse(AppUser entity) {
        return new AppUserResponse(
                entity.getUserId(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getEmail(),
                entity.getUsername(),
                entity.getRole()
        );
    }
}
