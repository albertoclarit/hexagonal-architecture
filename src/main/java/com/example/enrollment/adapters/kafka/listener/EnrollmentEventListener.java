package com.example.enrollment.adapters.kafka.listener;

import com.example.enrollment.adapters.kafka.event.EnrollStudentEvent;
import com.example.enrollment.application.port.inbound.EnrollmentUseCases;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class EnrollmentEventListener {

    private static final Logger logger = LoggerFactory.getLogger(EnrollmentEventListener.class);

    private final EnrollmentUseCases enrollmentUseCases;

    public EnrollmentEventListener(EnrollmentUseCases enrollmentUseCases) {
        this.enrollmentUseCases = enrollmentUseCases;
    }

    @KafkaListener(topics = "enrollment-commands", groupId = "enrollment-service")
    public void handleEnrollmentCommand(EnrollStudentEvent event) {
        try {
            logger.info("Received enrollment command: studentId={}, courseId={}", event.studentId(), event.courseId());
            enrollmentUseCases.enroll(event.studentId(), event.courseId());
            logger.info("Successfully processed enrollment command: studentId={}, courseId={}", event.studentId(), event.courseId());
        } catch (Exception e) {
            logger.error("Failed to process enrollment command: studentId={}, courseId={}", event.studentId(), event.courseId(), e);
            throw e;
        }
    }
}
