package com.streaming.streaming_platform;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(
        info = @Info(
                title = "streaming-platform",
                version = "1.0",
                description = "API documentation for streaming platform"
        )
)
@SpringBootApplication
public class StreamingPlatformApplication {

    public static void main(String[] args) {

        SpringApplication.run(StreamingPlatformApplication.class, args);
    }

}