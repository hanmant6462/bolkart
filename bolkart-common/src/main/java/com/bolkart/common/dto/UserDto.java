package com.bolkart.common.dto;

import com.bolkart.common.enums.Role;
import lombok.Data;

@Data
public class UserDto {
    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    private Role role;
}
