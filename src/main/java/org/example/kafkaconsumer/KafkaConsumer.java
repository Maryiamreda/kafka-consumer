package org.example.kafkaconsumer;


import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {
    private final KafkaTemplate<String, String> kafkaTemplate;

    public KafkaConsumer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(
            topics = "my_topic",
            groupId = "my-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void listen(String message) {
        if (message.contains("error")) {
            // trigger Kafka's DefaultErrorHandler
            throw new RuntimeException("Dead letter");
        }
        System.out.println("Received Message: " + message);
    }

    @KafkaListener(topics = "my_topic.DLT", groupId = "my-group-dlt")
    public void listenDeadLetter(ConsumerRecord<String, String> record) {
        System.out.println("Dead letter: " + record.value());
    }
}

