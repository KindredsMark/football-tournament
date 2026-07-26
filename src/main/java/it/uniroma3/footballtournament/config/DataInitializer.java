package it.uniroma3.footballtournament.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import it.uniroma3.footballtournament.model.User;
import it.uniroma3.footballtournament.repository.UserRepository;

@Component
public class DataInitializer implements CommandLineRunner {


    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;


    public DataInitializer(UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;

    }



    @Override
    public void run(String... args) throws Exception {


        if (userRepository.findByUsername("admin").isEmpty()) {


            User admin = new User();

            admin.setUsername("admin");
            admin.setEmail("admin@football.com");

            admin.setPassword(
                    passwordEncoder.encode("admin")
            );

            admin.setRole("ADMIN");


            userRepository.save(admin);

        }



        if (userRepository.findByUsername("user").isEmpty()) {


            User user = new User();

            user.setUsername("user");
            user.setEmail("user@football.com");

            user.setPassword(
                    passwordEncoder.encode("user")
            );

            user.setRole("USER");


            userRepository.save(user);

        }

    }

}