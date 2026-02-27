package com.symptomassistant.symptom_assistant.user;

import com.symptomassistant.symptom_assistant.user.entity.User;
import com.symptomassistant.symptom_assistant.user.entity.UserRole;
import org.springframework.stereotype.Service;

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
}
