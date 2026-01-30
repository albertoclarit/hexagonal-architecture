package com.example.enrollment.adapters.kafka.publisher;

import com.example.enrollment.adapters.kafka.event.EnrollmentSuccessfulEvent;
import com.example.enrollment.application.port.outbound.EnrollmentEventPublisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class EnrollmentKafkaPublisher implements EnrollmentEventPublisher {

    private static final Logger logger = LoggerFactory.getLogger(EnrollmentKafkaPublisher.class);
    private static final String TOPIC = "enrollment-events";

    private final KafkaTemplate<String, EnrollmentSuccessfulEvent> kafkaTemplate;

    public EnrollmentKafkaPublisher(KafkaTemplate<String, EnrollmentSuccessfulEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void publishEnrollmentSuccessful(EnrollmentSuccessfulEvent event) {
        try {
            logger.info("Publishing enrollment successful event: enrollmentId={}, studentId={}, courseId={}", 
                    event.enrollmentId(), event.studentId(), event.courseId());
            kafkaTemplate.send(TOPIC, event.enrollmentId().toString(), event);
            logger.info("Successfully published enrollment event: enrollmentId={}", event.enrollmentId());
        } catch (Exception e) {
            logger.error("Failed to publish enrollment event: enrollmentId={}", event.enrollmentId(), e);
            throw new RuntimeException("Failed to publish enrollment event", e);
        }
    }
}
