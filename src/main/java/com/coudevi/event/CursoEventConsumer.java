package com.coudevi.event;

import com.coudevi.dto.CursoResponse;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class CursoEventConsumer {

    @KafkaListener(topics = "producer-topic")
    public void cursoEventoConsumer(@Payload CursoResponse cursoResponse){
        System.out.println("Evento consumido: " + cursoResponse.toString());
    }
}
