package dev.inventory.producer;

// ข้อมูลที่จำเป็นเมื่อปิดการขาย ส่งต่อให้ทีมการเงินไปคิดค่าคอมมิชชั่น
public record ListingClosedEvent(
  String listingId,
  String buyerId,
  double finalSellingPrice,
  String closedAt
) {}
