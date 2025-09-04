package com.rupesh.workout;
import com.rupesh.workout.user.User;
import com.rupesh.workout.user.UserHttpClient;
import com.rupesh.workout.user.UserRestClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

import java.util.List;


@SpringBootApplication
public class WorkoutApplication {

    private static final Logger log = LoggerFactory.getLogger(WorkoutApplication.class);

	public static void main(String[] args) {

        SpringApplication.run(WorkoutApplication.class, args);



        log.info("Workout Application Started");
	}


    @Bean
    UserHttpClient userHttpClient() {
        RestClient restClient = RestClient.create("https://jsonplaceholder.typicode.com/");
        HttpServiceProxyFactory factory=HttpServiceProxyFactory.builderFor(RestClientAdapter.create(restClient)).build();
        return factory.createClient(UserHttpClient.class);
    }

    @Bean
    CommandLineRunner runner(UserHttpClient userRestClient) {
        return args -> {
            List<User> users = userRestClient.findAll();
            System.out.println(users);
            User user = userRestClient.findById(1);
            System.out.println(user);
        };
    }

}
