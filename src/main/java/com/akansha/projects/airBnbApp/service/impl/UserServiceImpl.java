package com.akansha.projects.airBnbApp.service.impl;

import com.akansha.projects.airBnbApp.dto.ProfileUpdateDto;
import com.akansha.projects.airBnbApp.entity.User;
import com.akansha.projects.airBnbApp.exception.ResourceNotFoundException;
import com.akansha.projects.airBnbApp.repository.UserRepository;
import com.akansha.projects.airBnbApp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import static com.akansha.projects.airBnbApp.util.AppUtils.getCurrentUser;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService, UserDetailsService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not fount with : {}" +  id));
    }

    @Override
    public void updateProfile(ProfileUpdateDto profileUpdateDto) {
        User user = getCurrentUser();

        if(profileUpdateDto.getName() != null){
            user.setName(profileUpdateDto.getName());
        }

        userRepository.save(user);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByEmail(username).orElse(null);
    }
}
