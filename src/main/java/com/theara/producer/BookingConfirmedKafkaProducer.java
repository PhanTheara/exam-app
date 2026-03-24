package com.theara.producer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.theara.dto.BookingConfirmedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
@Component
@Slf4j
public class BookingConfirmedKafkaProducer {

    private final ObjectMapper objectMapper;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public BookingConfirmedKafkaProducer(ObjectMapper objectMapper, KafkaTemplate<String, String> kafkaTemplate) {
        this.objectMapper = objectMapper;
        this.kafkaTemplate = kafkaTemplate; //  assigned
    }
    @Value("${notification.topic.booking-confirmed}")
    private String notificationTopic; //  private

    public void send(BookingConfirmedEvent bookingConfirmedEvent) { //  send not sent
        try {
            kafkaTemplate.send(notificationTopic, objectMapper.writeValueAsString(bookingConfirmedEvent));
            log.info("Sent booking confirmed event: {}", bookingConfirmedEvent);
        } catch (Exception e) {
            log.error("Failed to send booking confirmed event: {}", bookingConfirmedEvent, e);
        }
    }

    @Scheduled(fixedRateString = "${scheduler.room-sync.rate}")
    public void checkLiveAvailability() {
        log.debug("Checking live room availability");
    }
}