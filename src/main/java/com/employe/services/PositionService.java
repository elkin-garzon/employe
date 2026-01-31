package com.employe.services;

import com.employe.models.PositionModel;
import com.employe.repositories.PositionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PositionService {

    private final PositionRepository positionRepository;

    public PositionService( PositionRepository positionRepository) {
        this.positionRepository = positionRepository;
    }

    public List<PositionModel> getAllPosition() {
        return positionRepository.findAll();
    }

    public PositionModel createPosition(PositionModel position) {
        return positionRepository.save(position);
    }
}
