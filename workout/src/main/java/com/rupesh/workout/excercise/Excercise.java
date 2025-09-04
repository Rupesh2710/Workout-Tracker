package com.rupesh.workout.excercise;

import jakarta.validation.constraints.Positive;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("exercise")
public record Excercise(
        @Id
        Integer id,
        LocalDateTime startedon,
        LocalDateTime completedon,
        @Positive
        Integer setsforchest,
        @Positive
        Integer setsforback,
        @Positive
        Integer setsforshoulders,
        @Positive
        Integer setsforbiceps,
        @Positive
        Integer setsfortriceps,
        @Positive
        Integer setsforquads,
        @Positive
        Integer setsforhams,
        Location location,
        @Version
        Integer version



)  {
    public Excercise {
        if (!completedon.isAfter(startedon)) {
            throw new IllegalArgumentException("Completed On must be after Started On");
        }
    }
}
