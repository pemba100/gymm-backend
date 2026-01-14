package com.gymmanagement.gymSystem.repository;


import com.gymmanagement.gymSystem.entity.Exercise;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExerciseRepository extends JpaRepository<Exercise, Long> {
}
