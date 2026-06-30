package com.supradeep.REST.repository;

import com.supradeep.REST.dto.CreateUserDto;
import com.supradeep.REST.dto.UserDto;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Repository
public class UserRepository {
    List<UserDto> users = new ArrayList<>();

    public UserRepository() {
        users.add(new UserDto(UUID.randomUUID().toString(), "Supradeep", "abc@email.com"));
        users.add(new UserDto(UUID.randomUUID().toString(), "_", "def@email.com"));
        users.add(new UserDto(UUID.randomUUID().toString(), "Mukherjee", "xyz@email.com"));
    }

    public UserDto save(CreateUserDto userDto) {
        UserDto user=new UserDto(UUID.randomUUID().toString(),userDto.getName(),userDto.getEmail());
        users.add(user);
        return user;
    }

    public List<UserDto> findAll() {
        return users;
    }

    public UserDto findUserById(String id) {
        for (UserDto user : users) if (Objects.equals(user.getId(), id)) return user;
        return null;
    }

    public UserDto update(String id, CreateUserDto userDto) {
        for (UserDto user : users) if (Objects.equals(user.getId(), id)) {
            user.setName(userDto.getName());
            user.setEmail(userDto.getEmail());
        }
        return null;
    }

    public void delete(String id) {
        users.removeIf(user -> Objects.equals(user.getId(), id));
    }
}
