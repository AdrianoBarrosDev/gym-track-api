package com.adev.gymtrack.service;

import com.adev.gymtrack.Util;
import com.adev.gymtrack.dto.CreateUserDto;
import com.adev.gymtrack.entity.User;
import com.adev.gymtrack.exception.UsernameAlreadyExistsException;
import com.adev.gymtrack.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UUID createUser(CreateUserDto createUserDto) {
        User newUser = new User(
                createUserDto.username(),
                createUserDto.email(),
                createUserDto.password(),
                Instant.now(),
                null);

        if(validUser(newUser)) {
            if(!userRepository.existsByUsername(newUser.getUsername())) {
                User createdUser = userRepository.save(newUser);
                return createdUser.getUserId();
            }
            throw new UsernameAlreadyExistsException(newUser.getUsername());
        }
        return null;
    }

    public List<User> listAllUsers() {
        return userRepository.findAll();
    }

    public boolean deleteUser(String userIdStr) {
        UUID userId = UUID.fromString(userIdStr);
        Optional<User> userFound = userRepository.findById(userId);
        if(userFound.isPresent()) {
            userRepository.deleteById(userId);
            return true;
        }
        return false;
    }

    private boolean validUser(User user) {
        if(Util.isNullOrEmpty(user.getUsername())) return false;
        if(Util.isNullOrEmpty(user.getEmail())) return false;
        return !Util.isNullOrEmpty(user.getPassword());
    }

}
