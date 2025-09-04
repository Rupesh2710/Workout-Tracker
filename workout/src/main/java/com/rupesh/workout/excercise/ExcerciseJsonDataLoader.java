package com.rupesh.workout.excercise;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.asm.TypeReference;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.InputStream;
@Component
public class ExcerciseJsonDataLoader implements CommandLineRunner {


    private static final Logger log = LoggerFactory.getLogger(ExcerciseJsonDataLoader.class);
    private final JdbcClientExerciseRepository exerciseRepository;
    private final ObjectMapper objectMapper;

    public ExcerciseJsonDataLoader(JdbcClientExerciseRepository exerciseRepository, ObjectMapper objectMapper) {
        this.exerciseRepository = exerciseRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    public void run(String... args) throws Exception {
        if(exerciseRepository.count()==0){
            try(InputStream inputStream = TypeReference.class.getResourceAsStream("/data/excercises.json")){
                Excercises allExcercises= objectMapper.readValue(inputStream, Excercises.class);
                log.info("Reading {} excercises from JSON data and saving to in-memory collection.", allExcercises.excercises().size());
                exerciseRepository.saveall(allExcercises.excercises());

            } catch(Exception e){
                throw new RuntimeException("Failed to read JSON data", e);
            }
        } else {
            log.info("Not loading Runs from JSON data because the collection contains data.");
        }

    }
}
