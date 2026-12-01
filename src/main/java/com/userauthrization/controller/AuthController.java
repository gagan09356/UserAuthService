package com.userauthrization.controller;

import com.userauthrization.dto.AuthDto;
import com.userauthrization.dto.UserDto;
import com.userauthrization.model.User;
import com.userauthrization.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UserDto> registerUser(@RequestBody @Valid AuthDto authDto){
        try{
           User user = authService.register(authDto);
           UserDto userDto = new UserDto();
           userDto.setEmail(user.getEmail());
           userDto.setId(user.getId());
           userDto.setRole(user.getRole());
           return new ResponseEntity<>(userDto, HttpStatus.CREATED);
        }catch(RuntimeException ex){
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }catch (Exception ex){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody @Valid AuthDto authDto){
        try{
           String token =  authService.login(authDto);
           if(token == null){ return new ResponseEntity<>("", HttpStatus.UNAUTHORIZED); }
           return new ResponseEntity<>(token, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

    }
}
