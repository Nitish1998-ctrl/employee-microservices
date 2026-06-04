package com.example.kafkaProducer;

import io.micrometer.tracing.Tracer;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BatchKafkaProducer {

    private final Tracer tracer;
    private final KafkaTemplate<String, Object> kafkaTemplate;

//    public void publish(
//            String topic,
//            Object event
//    ) {
//
//        try {
//
//            kafkaTemplate
//                    .send(topic, event)
//                    .get();
//
//            System.out.println(
//                    "Published Event to " + topic
//            );
//
//        } catch (Exception ex) {
//
//            ex.printStackTrace();
//        }
//    }

    public void publish(
            String topic,
            Object event
    ) {

        try {

            var result =
                    kafkaTemplate
                            .send(topic, event)
                            .get();

            System.out.println(
                    "CURRENT SPAN1 = "
                            + tracer.currentSpan()
            );

            result.getProducerRecord()
                    .headers()
                    .forEach(header ->
                            System.out.println(
                                    header.key()
                                            + " = "
                                            + new String(header.value())
                            ));

        } catch (Exception ex) {

            ex.printStackTrace();
        }
    }
}
