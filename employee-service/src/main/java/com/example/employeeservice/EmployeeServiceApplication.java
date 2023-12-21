package com.example.employeeservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
//@ImportAutoConfiguration({FeignAutoConfiguration.class})
public class EmployeeServiceApplication {


	//-----> Rest Template
//	@Bean
//	public RestTemplate restTemplate()
//	{
//		return new RestTemplate();
//	}

	//----->  Webclient
//@Bean
//public WebClient webClient()
//{
//	return WebClient.builder().build();
//}



	public static void main(String[] args) {
		SpringApplication.run(EmployeeServiceApplication.class, args);
	}
}
