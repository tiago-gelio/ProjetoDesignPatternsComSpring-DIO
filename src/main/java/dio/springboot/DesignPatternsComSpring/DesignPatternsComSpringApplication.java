package dio.springboot.DesignPatternsComSpring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class DesignPatternsComSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(DesignPatternsComSpringApplication.class, args);
	}

}
