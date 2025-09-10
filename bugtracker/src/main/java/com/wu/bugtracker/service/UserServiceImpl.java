package com.wu.bugtracker.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.wu.bugtracker.ResponseDTO.MessageResponseDTO;
import com.wu.bugtracker.ResponseDTO.UserInfoResponseDTO;
import com.wu.bugtracker.dao.UserRepository;
import com.wu.bugtracker.entity.User;
import com.wu.bugtracker.exception.ResourceNotFoundException;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public MessageResponseDTO saveUser(User user) {
        // encode password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User u = userRepository.save(user);
        MessageResponseDTO m= new MessageResponseDTO("User is added successfully!!", u.getId());
        System.out.println(m);
        return m;
        }

    @Override
    public Optional<UserInfoResponseDTO> getUserById(Long id) {
        return userRepository.findById(id)
            .map(user -> new UserInfoResponseDTO(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole()
            ));
    }

    @Override
    public Optional<UserInfoResponseDTO> getUserByEmail(String email) {
        return userRepository.findByEmail(email)
            .map(user -> new UserInfoResponseDTO(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole()
            ));
    }

    @Override
    public List<UserInfoResponseDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(user -> new UserInfoResponseDTO(
                    user.getId(),
                    user.getUsername(),
                    user.getEmail(),
                    user.getRole()
                ))
                .collect(Collectors.toList());
    }

    @Override
    public MessageResponseDTO deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("User not found with id " + id);
        }
        userRepository.deleteById(id);
        return new MessageResponseDTO("User with id " + id + " deleted successfully", id);
    }

    @Override
    public MessageResponseDTO updateUser(Long id, User updatedUser) {
        return userRepository.findById(id).map(user -> {
            user.setUsername(updatedUser.getUsername());
            user.setEmail(updatedUser.getEmail());
            user.setRole(updatedUser.getRole());

            if (updatedUser.getPassword() != null && !updatedUser.getPassword().isBlank()) {
                user.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
            }
            User u = userRepository.save(user);
            return new MessageResponseDTO("Information of user with id " + u.getId() + " is updated successfully", u.getId());
        }).orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id));
    }
}
