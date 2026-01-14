package com.gymmanagement.gymSystem.controller;
import com.gymmanagement.gymSystem.entity.*;
import com.gymmanagement.gymSystem.service.gym.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class GymController {

    private final ExerciseService exerciseService;
    private final MuscleGroupService muscleGroupService;
    private final RoutineService routineService;

    public GymController(
            ExerciseService exerciseService,
            MuscleGroupService muscleGroupService,
            RoutineService routineService) {
        this.exerciseService = exerciseService;
        this.muscleGroupService = muscleGroupService;
        this.routineService = routineService;
    }

    // EXERCISE
    @GetMapping("/exercises")
    public List<Exercise> getExercises() {
        return exerciseService.getAll();
    }

    @PostMapping("/exercises")
    public Exercise createExercise(@RequestBody Exercise e) {
        return exerciseService.create(e);
    }

    @PutMapping("/exercises/{id}")
    public Exercise updateExercise(@PathVariable Long id, @RequestBody Exercise e) {
        return exerciseService.update(id, e);
    }

    @DeleteMapping("/exercises/{id}")
    public void deleteExercise(@PathVariable Long id) {
        exerciseService.delete(id);
    }

    // MUSCLE GROUP
    @GetMapping("/musclegroups")
    public List<MuscleGroup> getMuscleGroups() {
        return muscleGroupService.getAll();
    }

    @PostMapping("/musclegroups")
    public MuscleGroup createMuscleGroup(@RequestBody MuscleGroup m) {
        return muscleGroupService.create(m);
    }

    @PutMapping("/musclegroups/{id}")
    public MuscleGroup updateMuscleGroup(@PathVariable Long id, @RequestBody MuscleGroup m) {
        return muscleGroupService.update(id, m);
    }

    @DeleteMapping("/musclegroups/{id}")
    public void deleteMuscleGroup(@PathVariable Long id) {
        muscleGroupService.delete(id);
    }

    @GetMapping("/routines")
    public List<Routine> getRoutines() {
        return routineService.getAll();
    }

    @PostMapping("/routines")
    public Routine createRoutine(@RequestBody Routine r) {
        return routineService.create(r);
    }

    @PutMapping("/routines/{id}")
    public Routine updateRoutine(@PathVariable Long id, @RequestBody Routine r) {
        return routineService.update(id, r);
    }

    @DeleteMapping("/routines/{id}")
    public void deleteRoutine(@PathVariable Long id) {
        routineService.delete(id);
    }
}

