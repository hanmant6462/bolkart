package com.bolkart.service;

import com.bolkart.common.dto.UserDto;
import com.bolkart.common.dto.UserRegistrationDto;

public interface UserService {
    UserDto registerUser(UserRegistrationDto registrationDto);
    UserDto getUserProfile(String email);
    UserDto updateUserProfile(String email, UserDto userDto);
}
