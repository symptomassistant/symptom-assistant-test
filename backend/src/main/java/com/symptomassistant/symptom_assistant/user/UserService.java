package com.symptomassistant.symptom_assistant.user;

import com.symptomassistant.symptom_assistant.user.dto.UserDto;
import com.symptomassistant.symptom_assistant.user.entity.User;
import com.symptomassistant.symptom_assistant.user.entity.UserRole;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User create(String username, String password, UserRole role) {
        User user = new User(username, password, role);
        return this.userRepository.save(user);
    }

    public Optional<User> findByUsername(String username) {
        return this.userRepository.findByUsername(username);
    }

    public UserDto findById(Long id) {
        User user = this.userRepository
                .findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No such user"));

        return new UserDto(user.getId(), user.getUsername(), user.getRole());
    }
}
