package com.userauthrization.dto;

import com.userauthrization.model.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDto {
    private Long id;
    private String email;
    private Role role;
}
