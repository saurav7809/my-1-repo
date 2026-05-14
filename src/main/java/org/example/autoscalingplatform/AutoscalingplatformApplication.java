package org.example.autoscalingplatform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class AutoscalingplatformApplication {

    public static void main(String[] args) {
        SpringApplication.run(AutoscalingplatformApplication.class, args);

        System.out.println("\n======================================================================");
        System.out.println("  🚀 CLOUD-AGNOSTIC AUTO-SCALING PLATFORM STARTED SUCCESSFULLY!");
        System.out.println("======================================================================");
        System.out.println("📊 Swagger API Docs: http://localhost:8080/swagger-ui.html");
        System.out.println("🗄️  H2 Database Console: http://localhost:8080/h2-console");
        System.out.println("💚 Health Check: http://localhost:8080/health");
        System.out.println("📈 Actuator: http://localhost:8080/actuator");
        System.out.println("======================================================================\n");
    }
}