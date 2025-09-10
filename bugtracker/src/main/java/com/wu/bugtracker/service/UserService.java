package com.wu.bugtracker.service;

import java.util.List;
import java.util.Optional;

import com.wu.bugtracker.ResponseDTO.MessageResponseDTO;
import com.wu.bugtracker.ResponseDTO.UserInfoResponseDTO;
import com.wu.bugtracker.entity.User;

public interface UserService {
	MessageResponseDTO saveUser(User user);
	Optional<UserInfoResponseDTO> getUserById(Long id);
    Optional<UserInfoResponseDTO> getUserByEmail(String email);
    List<UserInfoResponseDTO> getAllUsers();
    MessageResponseDTO deleteUser(Long id);
    MessageResponseDTO updateUser(Long id, User userDetails);
}
