package com.akansha.projects.airBnbApp.service;

import com.akansha.projects.airBnbApp.entity.User;
import org.springframework.security.core.userdetails.UserDetails;

public interface IUserService {

    User getUserById(Long id);
}
