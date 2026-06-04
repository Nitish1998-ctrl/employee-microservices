package com.example.writer;

import com.example.product.Events.EmiCalculatedEvent;
import com.example.kafkaProducer.BatchKafkaProducer;
import com.example.models.EmiSchedule;
import com.example.repository.EmiRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class EmiCalculationWriter implements ItemWriter<EmiSchedule> {

    private final EmiRepository repository;

    private final BatchKafkaProducer kafkaProducer;

    @Override
    public void write(Chunk<? extends EmiSchedule> chunk) throws Exception {

        for(EmiSchedule emi : chunk) {

            repository.save(emi);

            EmiCalculatedEvent event =
                    new EmiCalculatedEvent(
                            emi.getLoanId(),
                            1L,
                            emi.getEmiAmount(),
                            "EMI_GENERATED",
                            LocalDateTime.now()
                    );

            kafkaProducer.publish(
                    "emi-topic",
                    event
            );

            System.out.println(
                    "EMI Event Published"
            );
        }
    }
}
