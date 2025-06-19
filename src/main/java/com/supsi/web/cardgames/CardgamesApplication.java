package com.supsi.web.cardgames;

import com.supsi.web.cardgames.model.Role;
import com.supsi.web.cardgames.model.User;
import com.supsi.web.cardgames.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

// commentino
@SpringBootApplication
public class CardgamesApplication {
	private final PasswordEncoder passwordEncoder =  new BCryptPasswordEncoder();

	public static void main(String[] args) {
		SpringApplication.run(CardgamesApplication.class, args);
	}

	@Bean
	public CommandLineRunner demo(UserRepository repository) {
		return (args) -> {
			if(repository.findByUsername("admin").isEmpty()) { // se non trovo salvato un admin lo aggiungo
				User user = new User("admin",
						passwordEncoder.encode("admin"),
						"admin firstname",
						"admin secondname",
						Role.ROLE_ADMIN);
				repository.save(user);
			}
		};
	}
}
