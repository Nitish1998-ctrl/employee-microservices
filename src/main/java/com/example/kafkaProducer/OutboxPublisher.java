package com.example.kafkaProducer;

import com.example.models.OutboxEvent;
import com.example.product.Events.SalaryProcessedEvent;
import com.example.repository.OutboxEventRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OutboxPublisher {

    private final OutboxEventRepository repository;

    private final KafkaTemplate<String,Object> kafkaTemplate;

    private final ObjectMapper mapper;

    @Transactional
    public void publishPendingEvents() {

        List<OutboxEvent> events =
                repository.findTop100ByStatusOrderByIdAsc(
                        "PENDING"
                );
        System.out.println(
                "Pending Events Found = " + events.size()
        );

        for (OutboxEvent event : events) {

            try {

                SalaryProcessedEvent payload =
                        mapper.readValue(
                                event.getPayload(),
                                SalaryProcessedEvent.class
                        );

                kafkaTemplate.send(
                        event.getTopic(),
                        payload
                ).get();

                event.setStatus("SENT");

                event.setProcessedAt(
                        LocalDateTime.now()
                );

            } catch (Exception ex) {

                Integer retryCount =
                        event.getRetryCount() == null
                                ? 0
                                : event.getRetryCount();

                retryCount++;

                event.setRetryCount(retryCount);

                if (retryCount >= 5) {

                    event.setStatus(
                            "FAILED"
                    );
                }

                System.out.println(
                        "Outbox publish failed. EventId="
                                + event.getId()
                                + " Retry="
                                + retryCount
                );
            }
        }

        repository.saveAll(events);
    }
}
