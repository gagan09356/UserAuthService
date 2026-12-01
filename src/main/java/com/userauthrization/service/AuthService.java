package com.userauthrization.service;

import com.userauthrization.dto.AuthDto;
import com.userauthrization.dto.UserDto;
import com.userauthrization.model.Role;
import com.userauthrization.model.User;
import com.userauthrization.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    public User register(AuthDto authDto) {
        if(userRepository.existsByEmail(authDto.getEmail())) throw new RuntimeException("User already exists");
        User user = new User();
        user.setEmail(authDto.getEmail());
        user.setRole(Role.USER);
        user.setPassword(passwordEncoder.encode(authDto.getPassword()));
        user.setCreatedAt(new Date());
        user.setUpdatedAt(new Date());
        user = userRepository.save(user);
        return user;
    }

    public String login(AuthDto authDto) {
       User user = userRepository.findByEmail(authDto.getEmail()).orElseThrow(() -> new RuntimeException("User doesn't exists"));
       if(!passwordEncoder.matches(authDto.getPassword(), user.getPassword())) throw new RuntimeException("Wrong password");
       return jwtService.generateToken(user);
    }
}
