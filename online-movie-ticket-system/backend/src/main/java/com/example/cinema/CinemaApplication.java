package com.example.cinema;

import com.example.cinema.domain.Movie;
import com.example.cinema.repository.MovieRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CinemaApplication {

	public static void main(String[] args) {
		SpringApplication.run(CinemaApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(MovieRepository movieRepository) {
		return args -> {
			movieRepository.save(new Movie(null, "Inception", "A thief who steals corporate secrets through the use of dream-sharing technology is given the inverse task of planting an idea into the mind of a C.E.O.", "https://m.media-amazon.com/images/I/912AErFSBHL._AC_UF1000,1000_QL80_.jpg", 148));
			movieRepository.save(new Movie(null, "The Dark Knight", "When the menace known as the Joker wreaks havoc and chaos on the people of Gotham, Batman must accept one of the greatest psychological and physical tests of his ability to fight injustice.", "https://m.media-amazon.com/images/I/811UBc2yEXL.jpg", 152));
			movieRepository.save(new Movie(null, "Interstellar", "A team of explorers travel through a wormhole in space in an attempt to ensure humanity's survival.", "https://m.media-amazon.com/images/I/91gD+3D0pGL._AC_UF1000,1000_QL80_.jpg", 169));
		};
	}
}
