package dev.inventory.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class InventoryProducerService {
  
  private final KafkaTemplate<String, String> kafkaTemplate;
  private static final String TOPIC_NAME = "inventory-events";

  public InventoryProducerService(KafkaTemplate<String, String> kafkaTemplate){
    this.kafkaTemplate = kafkaTemplate;
  }

  public void sendListingClosed(ListingClosedEvent event) {
    String jsonPayload = String.format(
      "{\"listingId\":\"%s\", \"buyerId\":\"%s\", \"finalSellingPrice\":%.2f, \"closedAt\":\"%s\"}",
      event.listingId(), event.buyerId(), event.finalSellingPrice(), event.closedAt()
    );

    kafkaTemplate.send(TOPIC_NAME, event.listingId(), jsonPayload);
    System.out.println("[Inventory Team] Done " + jsonPayload);
  }
}
