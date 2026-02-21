//
//package com.api.config;
//
//import io.swagger.v3.oas.models.OpenAPI;
//import io.swagger.v3.oas.models.servers.Server;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import java.util.List;
//
//@Configuration
//public class OpenApiConfig {
//
//    @Bean
//    public OpenAPI openAPI() {
//        Server localServer = new Server();
//        localServer.setUrl("http://localhost:8080");
//        localServer.setDescription("Local development server");
//
//        return new OpenAPI()
//                .servers(List.of(localServer));
//    }
//}
