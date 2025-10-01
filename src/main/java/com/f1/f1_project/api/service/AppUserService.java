package com.f1.f1_project.api.service;

import com.f1.f1_project.api.entity.user.AppUser;

import java.util.Optional;

public interface AppUserService {
    AppUser registerUser(AppUser user);
    Optional<AppUser> findByUsername(String username);
}