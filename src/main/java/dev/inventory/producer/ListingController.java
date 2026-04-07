package dev.inventory.producer;

import java.time.format.DateTimeFormatter;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RestController
public class ListingController {

    private final InventoryProducerService producerService;

    public ListingController(InventoryProducerService producerService) {
        this.producerService = producerService;
    }

    // ตัวอย่างการเรียกใช้งาน http://localhost:8080/close-listing?listingId=LST-9999&unitNo=1704&finalPrice=3450000
    @GetMapping("/close-listing")
    public String closeListing(
            @RequestParam String listingId, 
            @RequestParam String buyerId, 
            @RequestParam double finalSellingPrice) {

        String closedAt = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        ListingClosedEvent event = new ListingClosedEvent(listingId, buyerId, finalSellingPrice, closedAt);
        producerService.sendListingClosed(event); 
        
        return "Success! Listing " + listingId + " has been closed for Buyer: " + buyerId + "and event sent to Kafka.";
    }
}