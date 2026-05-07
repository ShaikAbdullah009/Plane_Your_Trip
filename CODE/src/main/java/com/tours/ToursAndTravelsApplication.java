package com.tours;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.tours.models.User;
import com.tours.services.impl.UserService;

@SpringBootApplication

public class ToursAndTravelsApplication {

    private static final Logger log = LoggerFactory.getLogger(ToursAndTravelsApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(ToursAndTravelsApplication.class, args);
    }

//    @Bean
//    public CommandLineRunner demo(UserService srv) {
//        return (args) -> {
//            if (srv.getAllUsers().size() == 0) {
//                User user = new User();
//                user.setId(Long.valueOf("admin"));
//                user.setPassword("admin123");
//                user.setRole("Admin");
//                user.setGender("Male");
//                user.setAddress("Noida");
//                user.setPhoneNumber("9811763737");
//                user.setName("Administrator");
//                srv.saveUser(user);
//                log.info("Admin user created successfully");
//            }
//        };
//    }
}
