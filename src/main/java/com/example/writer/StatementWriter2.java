package com.example.writer;

import com.example.product.Events.StatementGeneratedEvent;
import com.example.kafkaProducer.BatchKafkaProducer;
import com.example.models.AccountStatement;
import com.example.repository.StatementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class StatementWriter2 implements ItemWriter<AccountStatement> {

    private final StatementRepository repository;

    private final BatchKafkaProducer kafkaProducer;

    @Override
    public void write(Chunk<? extends AccountStatement> chunk) throws Exception {

        for(AccountStatement statement : chunk) {

            repository.save(statement);

            StatementGeneratedEvent event =
                    new StatementGeneratedEvent(
                            statement.getAccountId(),
                            statement.getStatementMonth(),
                            statement.getClosingBalance(),
                            LocalDateTime.now()
                    );

            kafkaProducer.publish(
                    "statement-topic",
                    event
            );

            System.out.println(
                    "Statement Event Published"
            );
        }
    }
}
