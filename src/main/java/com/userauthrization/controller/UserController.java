package com.userauthrization.controller;

import com.userauthrization.dto.UserDto;
import com.userauthrization.model.User;
import com.userauthrization.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class UserController{

    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<UserDto> validateUser(Authentication authentication) {
        Optional<User> optionalUser = userService.findUserByEmail(authentication.getName());
        if (optionalUser.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        User user = optionalUser.get();
        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setEmail(user.getEmail());
        userDto.setRole(user.getRole());
        return ResponseEntity.ok(userDto);
    }
}
