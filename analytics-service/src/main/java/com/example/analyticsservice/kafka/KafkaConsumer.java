package com.example.analyticsservice.kafka;

import com.google.protobuf.InvalidProtocolBufferException;
import game.events.GameEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {

    private static final Logger log = LoggerFactory.getLogger(KafkaConsumer.class);

    @KafkaListener(topics="game", groupId = "analytics-service")
    public void consumeEvent(byte[] event) {
        try {
            GameEvent gameEvent = GameEvent.parseFrom(event);
            // ... perform any business related to analytics here

            log.info("Received Game Event: [GameId={}], GameTitle={}", gameEvent.getGameId(), gameEvent.getTitle());
        } catch(InvalidProtocolBufferException e) {
            log.error("Error deserializing event {}", e.getMessage());
        }
    }
}
