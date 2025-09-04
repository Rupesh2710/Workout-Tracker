package com.rupesh.workout.excercise;

import org.springframework.data.repository.ListCrudRepository;

import java.util.List;

public interface ExerciseRepository extends ListCrudRepository<Excercise,Integer> {
    List<Excercise> findAllByLocation(Location location);
}
