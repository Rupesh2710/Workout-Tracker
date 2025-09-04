package com.rupesh.workout.excercise;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class TimezoneDebug {
    @PostConstruct
    public void checkTimezone() {
        System.out.println(">>> Hibernate timezone: " +
                System.getProperty("spring.jpa.properties.hibernate.jdbc.time_zone"));
    }
}
