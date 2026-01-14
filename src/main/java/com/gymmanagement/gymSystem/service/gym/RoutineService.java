package com.gymmanagement.gymSystem.service.gym;
import com.gymmanagement.gymSystem.entity.Routine;
import com.gymmanagement.gymSystem.repository.RoutineRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoutineService {

    private final RoutineRepository repository;

    public RoutineService(RoutineRepository repository) {
        this.repository = repository;
    }

    public List<Routine> getAll() {
        return repository.findAll();
    }

    public Routine create(Routine routine) {
        return repository.save(routine);
    }

    public Routine update(Long id, Routine routine) {
        Routine existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Routine not found"));

        existing.setName(routine.getName());
        existing.setSets(routine.getSets());
        existing.setReps(routine.getReps());

        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
