package com.gymmanagement.gymSystem.service.gym;


import com.gymmanagement.gymSystem.entity.Exercise;
import com.gymmanagement.gymSystem.repository.ExerciseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExerciseService {

    private final ExerciseRepository repository;

    public ExerciseService(ExerciseRepository repository) {
        this.repository = repository;
    }

    public List<Exercise> getAll() {
        return repository.findAll();
    }

    public Exercise create(Exercise exercise) {
        return repository.save(exercise);
    }

    public Exercise update(Long id, Exercise exercise) {
        Exercise existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Exercise not found"));

        existing.setName(exercise.getName());
        existing.setDescription(exercise.getDescription());
        existing.setInstruction(exercise.getInstruction());

        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
