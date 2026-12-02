package com.akansha.projects.airBnbApp.service.impl;

import com.akansha.projects.airBnbApp.dto.UserDto;
import com.akansha.projects.airBnbApp.dto.request.LoginRequestDto;
import com.akansha.projects.airBnbApp.dto.request.SignUpRequestDto;
import com.akansha.projects.airBnbApp.entity.User;
import com.akansha.projects.airBnbApp.enums.Role;
import com.akansha.projects.airBnbApp.exception.ResourceNotFoundException;
import com.akansha.projects.airBnbApp.repository.UserRepository;
import com.akansha.projects.airBnbApp.security.JWTService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private  final JWTService jwtService;

    public UserDto signUp(SignUpRequestDto payload) {

        User user = userRepository.findByEmail(payload.getEmail()).orElse(null);

        if(user != null) {
            throw new RuntimeException("User already present with the same email");
        }

        User newUser = modelMapper.map(payload, User.class);
        newUser.setRoles(Set.of(Role.GUEST));
        newUser.setPassword(passwordEncoder.encode(payload.getPassword()));
        newUser = userRepository.save(newUser);

        return modelMapper.map(newUser, UserDto.class);
    }

    public String[] login(LoginRequestDto loginRequestDto){
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                loginRequestDto.getEmail(), loginRequestDto.getPassword()
        ));

        User user = (User) authentication.getPrincipal();

        String[] arr = new  String[2];
        arr[0] = jwtService.generateAccessToken(user);
        arr[1] = jwtService.generateRefreshToken(user);

        return arr;

    }

    public String refreshToken(String token){
        Long id = jwtService.getUserIdFromToken(token);

        User user = userRepository.findById(id).orElseThrow( () ->  new ResourceNotFoundException("User not found with id: " + id));

        return jwtService.generateAccessToken(user);
    }
}
