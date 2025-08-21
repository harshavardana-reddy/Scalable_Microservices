package com.klef.jfsd.springboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;



@SpringBootApplication
@EnableDiscoveryClient
@RestController
public class ApiGatewayApplication {
	
	@Autowired
	private LoadBalancerClient loadBalancerClient;

	
	@GetMapping
	public String Home() {
		checkServices();
		return "API GATEWAY STARTED.......!! All services are running";
	}
	
	

	public static void main(String[] args) {
		
		SpringApplication.run(ApiGatewayApplication.class, args);
		System.out.println("API Gateway is Runnning ...!!!");
	}
	
	
	public void checkServices() {
	    try {
	        ServiceInstance instance1 = loadBalancerClient.choose("ADMIN_SERVICE");
	        ServiceInstance instance2 = loadBalancerClient.choose("FACULTY_SERVICE");
	        ServiceInstance instance3 = loadBalancerClient.choose("STUDENT_SERVICE");
	        System.out.println("Resolved instance-1: " + instance1.getUri());
	        System.out.println("Resolved instance-2: " + instance2.getUri());
	        System.out.println("Resolved instance-3: " + instance3.getUri());
	    } catch (Exception e) {
	        System.out.println("Error resolving " + e.getMessage());
	    }
	}
	
	@Bean
	RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
		ServiceInstance instance1 = loadBalancerClient.choose("ADMIN_SERVICE");
        ServiceInstance instance2 = loadBalancerClient.choose("FACULTY_SERVICE");
        ServiceInstance instance3 = loadBalancerClient.choose("STUDENT_SERVICE");
        return builder.routes()
            .route("admin_route", r -> r.path("/admin/**")
                .uri(instance1.getUri()))
            .route("faculty_route", r -> r.path("/faculty/**")
                .uri(instance2.getUri()))
            .route("student_route", r -> r.path("/student/**")
                .uri(instance3.getUri()))
            .build();
    }
    
	
	
	
	

}
