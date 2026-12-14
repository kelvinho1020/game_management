package com.example.gameservice.kafka;

import com.example.gameservice.model.Game;
import game.events.GameEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer {
    private static final Logger log = LoggerFactory.getLogger(KafkaProducer.class);
    private final KafkaTemplate<String, byte[]> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String, byte[]> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendEvent(Game game) {
        GameEvent event = GameEvent.newBuilder()
                .setGameId(game.getId().toString())
                .setTitle(game.getTitle())
                .setPlayed(game.getPlayed())
                .setEventType("GAME_CREATED")
                .build();
        try {
            kafkaTemplate.send("game", event.toByteArray());
        } catch(Exception e) {
            log.error("Error sending GameCreated even: {}", event);
        }
    }
}
