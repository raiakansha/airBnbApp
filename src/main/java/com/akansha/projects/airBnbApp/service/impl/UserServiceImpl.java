package com.akansha.projects.airBnbApp.service.impl;

import com.akansha.projects.airBnbApp.entity.User;
import com.akansha.projects.airBnbApp.exception.ResourceNotFoundException;
import com.akansha.projects.airBnbApp.repository.UserRepository;
import com.akansha.projects.airBnbApp.service.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements IUserService, UserDetailsService {

    private final UserRepository userRepository;
    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not fount with : {}" +  id));
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByEmail(username).orElse(null);
    }
}
