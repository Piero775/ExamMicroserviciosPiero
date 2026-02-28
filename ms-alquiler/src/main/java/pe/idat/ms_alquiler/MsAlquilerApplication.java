package pe.idat.ms_alquiler;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class MsAlquilerApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsAlquilerApplication.class, args);
	}

}