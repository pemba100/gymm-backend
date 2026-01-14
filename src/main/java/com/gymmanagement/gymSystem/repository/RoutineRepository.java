package com.gymmanagement.gymSystem.repository;


import com.gymmanagement.gymSystem.entity.Routine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoutineRepository extends JpaRepository<Routine, Long> {
}
