package n4d3sh1k4.expensCounter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
public class ExpensCounterApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExpensCounterApplication.class, args);
	}

}
