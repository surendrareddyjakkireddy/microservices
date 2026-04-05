package com.school.student;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@SpringBootApplication
@EnableFeignClients
@EnableDiscoveryClient
public class SchoolServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(SchoolServiceApplication.class, args);
	}

	/*
	 * @Bean public RestTemplate restTemplate() {
	 * System.out.println("hello this is rest template"); return new RestTemplate();
	 * }
	 */

	@Bean
	public WebClient.Builder webClientBuilder() {
		System.out.println("hello this is web client");
		return WebClient.builder().baseUrl("http://localhost:8084");
	}

	/*
	 * @Bean public AbstractDiscoveryClientOptionalArgs optionalArgs() { return new
	 * AbstractDiscoveryClientOptionalArgs() { }; }
	 */
}
