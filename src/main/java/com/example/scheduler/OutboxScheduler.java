package com.example.scheduler;


import com.example.kafkaProducer.OutboxPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OutboxScheduler {


    private final OutboxPublisher publisher;

    @Scheduled(fixedDelay = 5000)
    public void publishEvents() {

        System.out.println("OUTBOX SCHEDULER RUNNING");
        publisher.publishPendingEvents();
    }
}
