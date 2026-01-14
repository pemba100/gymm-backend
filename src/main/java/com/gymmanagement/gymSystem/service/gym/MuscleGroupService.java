package com.gymmanagement.gymSystem.service.gym;

import com.gymmanagement.gymSystem.entity.MuscleGroup;
import com.gymmanagement.gymSystem.repository.MuscleGroupRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MuscleGroupService {

    private final MuscleGroupRepository repository;

    public MuscleGroupService(MuscleGroupRepository repository) {
        this.repository = repository;
    }

    public List<MuscleGroup> getAll() {
        return repository.findAll();
    }

    public MuscleGroup create(MuscleGroup muscleGroup) {
        return repository.save(muscleGroup);
    }

    public MuscleGroup update(Long id, MuscleGroup muscleGroup) {
        MuscleGroup existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Muscle group not found"));

        existing.setName(muscleGroup.getName());
        existing.setDescription(muscleGroup.getDescription());

        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
