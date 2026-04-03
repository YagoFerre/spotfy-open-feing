package yago.ferreira.spotfy.openfeing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class SpotfyOpenFeingApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpotfyOpenFeingApplication.class, args);
	}

}
