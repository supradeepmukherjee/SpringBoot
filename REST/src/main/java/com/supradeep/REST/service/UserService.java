package com.supradeep.REST.service;

import com.supradeep.REST.dto.CreateUserDto;
import com.supradeep.REST.dto.UserDto;
import com.supradeep.REST.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    private UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public List<UserDto> getAllUsers(){
        return userRepository.findAll();
    }

    public UserDto getUserById(String id){
        return userRepository.findUserById(id);
    }

    public UserDto createUser(CreateUserDto userDto) {
        return userRepository.save(userDto);
    }

    public UserDto updateUser(String id, CreateUserDto userDto) {
        if(userRepository.findUserById(id) == null) return null;

        return userRepository.update(id, userDto);
    }

    public void deleteUser(String id) {
        if(userRepository.findUserById(id) != null) userRepository.delete(id);
    }
}
