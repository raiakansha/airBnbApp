package com.akansha.projects.airBnbApp.service;

import com.akansha.projects.airBnbApp.dto.ProfileUpdateDto;
import com.akansha.projects.airBnbApp.entity.User;

public interface UserService {

    User getUserById(Long id);

    void updateProfile(ProfileUpdateDto profileUpdateDto);
}
