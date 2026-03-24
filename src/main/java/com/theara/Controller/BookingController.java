package com.theara.Controller;


import com.theara.dto.BookingConfirmedEvent;
import com.theara.producer.BookingConfirmedKafkaProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/booking")
public class BookingController {
    // inject model  for producer for testing kafka
    private final BookingConfirmedKafkaProducer producer;

    public BookingController(BookingConfirmedKafkaProducer producer) {
        this.producer = producer;
    }

    /*create controller for  testing producer for testing post data data testing  in postman
    http://localhost:8084/api/v1/booking/confirmed
      header
      -- Content-Type
      -- application json
    {
        "bookingId": "BK-001",
            "userId": "USR-123",
            "msg": "Booking confirmed for user Theara"
    }
     */
    @PostMapping("/confirmed")
    public ResponseEntity<String> confirmBooking(@RequestBody BookingConfirmedEvent event) {
        producer.send(event);
        return ResponseEntity.ok("Booking confirmed event sent successfully");
    }
}
