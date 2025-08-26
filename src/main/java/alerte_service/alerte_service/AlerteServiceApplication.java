package alerte_service.alerte_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class AlerteServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(AlerteServiceApplication.class, args);
	}

}
