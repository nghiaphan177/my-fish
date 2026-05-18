package asia.rgp.myfish;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class AquariumCoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(AquariumCoreApplication.class, args);
	}

}
