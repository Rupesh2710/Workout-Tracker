package com.rupesh.workout.excercise;


import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/exercises")
public class ExerciseController {

    private final ExerciseRepository exerciseRepository;

    public ExerciseController(ExerciseRepository exerciseRepository) {
        this.exerciseRepository = exerciseRepository;
    }


    @GetMapping("")
    List<Excercise> findall(){
        return exerciseRepository.findAll();

    }



    @GetMapping("/{id}")
    Excercise findbyid(@PathVariable Integer id){
        Optional<Excercise> excercise=exerciseRepository.findById(id);
        if(excercise.isEmpty()){
             throw new ExerciseNotFound();
        }

        return excercise.get();

    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("")
    void create(@Valid @RequestBody Excercise excercise){
        exerciseRepository.save(excercise);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PutMapping("/{id}")
    void update(@Valid @RequestBody Excercise excercise,@PathVariable Integer id){
        exerciseRepository.save(excercise);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    void delete(@PathVariable Integer id){
        exerciseRepository.delete(exerciseRepository.findById(id).get());
    }

    @GetMapping("/location/{location}")
    List<Excercise> findByLocation(@PathVariable String location){
        return exerciseRepository.findAllByLocation(Location.valueOf(location));
    }

}
