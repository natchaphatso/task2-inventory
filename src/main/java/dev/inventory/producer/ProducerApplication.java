package dev.inventory.producer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@SpringBootApplication
public class ProducerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProducerApplication.class, args);
	}

    @Bean
    public ApplicationRunner runner(InventoryProducerService producerService) {
        return args -> {
            System.out.println("Simulating send auto event..");
            
            String closedAt = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            ListingClosedEvent autoEvent = new ListingClosedEvent("LST-AUTO", "VIP-001",5500000.0,  closedAt);
            
            producerService.sendListingClosed(autoEvent);
        };
    }

}
