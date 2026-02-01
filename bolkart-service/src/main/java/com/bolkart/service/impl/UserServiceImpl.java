package com.bolkart.service.impl;

import com.bolkart.common.dto.UserDto;
import com.bolkart.common.dto.UserRegistrationDto;
import com.bolkart.common.enums.Role;
import com.bolkart.common.exception.ResourceNotFoundException;
import com.bolkart.data.entity.Cart;
import com.bolkart.data.entity.User;
import com.bolkart.data.repository.CartRepository;
import com.bolkart.data.repository.UserRepository;
import com.bolkart.service.UserService;
import com.bolkart.service.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public UserDto registerUser(UserRegistrationDto registrationDto) {
        if (userRepository.existsByEmail(registrationDto.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = userMapper.toEntity(registrationDto);
        user.setPassword(passwordEncoder.encode(registrationDto.getPassword()));
        user.setRole(Role.CUSTOMER); // Default role

        User savedUser = userRepository.save(user);

        // Create a cart for the user
        Cart cart = Cart.builder()
                .user(savedUser)
                .totalPrice(BigDecimal.ZERO)
                .build();
        cartRepository.save(cart);

        return userMapper.toDto(savedUser);
    }

    @Override
    public UserDto getUserProfile(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));
        return userMapper.toDto(user);
    }

    @Override
    @Transactional
    public UserDto updateUserProfile(String email, UserDto userDto) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));

        user.setName(userDto.getName());
        user.setPhoneNumber(userDto.getPhoneNumber());
        
        User updatedUser = userRepository.save(user);
        return userMapper.toDto(updatedUser);
    }
}
