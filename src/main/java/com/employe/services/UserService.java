package com.employe.services;

import com.employe.models.PositionModel;
import com.employe.models.UserModel;
import com.employe.repositories.PositionRepository;
import com.employe.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PositionRepository positionRepository;

    public UserService(UserRepository userRepository, PositionRepository positionRepository) {
        this.userRepository = userRepository;
        this.positionRepository = positionRepository;
    }

    public List<UserModel> getAllEmployees() {
        return userRepository.findAll();
    }

    public UserModel getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
    }

    public UserModel createUser(UserModel user, Long positionId) {
        PositionModel position = positionRepository.findById(positionId).orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
        user.setPosition(position);
        return userRepository.save(user);
    }

    public List<UserModel> getUsersByPosition(Long positionId) {
        PositionModel position = positionRepository.findById(positionId).orElseThrow(() -> new RuntimeException("Position no encontrada"));
        return userRepository.findByPositionId(positionId);
    }
}
