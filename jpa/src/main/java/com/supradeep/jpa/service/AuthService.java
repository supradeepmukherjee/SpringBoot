package com.supradeep.jpa.service;

import com.supradeep.jpa.dto.CreateUserDto;
import com.supradeep.jpa.dto.LoginDto;
import com.supradeep.jpa.dto.LoginUserResDto;
import com.supradeep.jpa.dto.RegisteredUserResDto;
import com.supradeep.jpa.entities.Role;
import com.supradeep.jpa.entities.User;
import com.supradeep.jpa.repository.UserRepository;
import com.supradeep.jpa.security.JwtService;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@AllArgsConstructor
public class AuthService {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public RegisteredUserResDto registerUser(CreateUserDto createUserDto) {
        User user = new User();
        user.setName(createUserDto.getName());
        user.setEmail(createUserDto.getEmail());
        user.setPassword(passwordEncoder.encode(createUserDto.getPassword()));
        user.setRole(Role.USER);
        User savedUser = userRepository.save(user);
        return new RegisteredUserResDto(savedUser.getName(), savedUser.getId());
    }

    public LoginUserResDto loginUser(LoginDto loginDto) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword()));
        String jwtToken = jwtService.generateJwtToken((UserDetails) Objects.requireNonNull(authentication.getPrincipal()));
        return new LoginUserResDto(jwtToken);
    }
}
