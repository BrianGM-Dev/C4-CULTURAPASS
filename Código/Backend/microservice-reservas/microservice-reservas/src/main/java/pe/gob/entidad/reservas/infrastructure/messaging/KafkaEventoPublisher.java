package pe.gob.entidad.reservas.infrastructure.messaging;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import pe.gob.entidad.reservas.application.port.out.EventoPublisher;
import pe.gob.entidad.reservas.domain.event.ReservaCreadaEvent;

@Profile("kafka")
@Component
public class KafkaEventoPublisher implements EventoPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String topic;

    public KafkaEventoPublisher(KafkaTemplate<String, Object> kafkaTemplate,
                                @Value("${app.messaging.reserva-creada-topic}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    @Override
    public void publicar(ReservaCreadaEvent event) {

        kafkaTemplate.send(topic, event.reservaId().toString(), event);
    }
}
