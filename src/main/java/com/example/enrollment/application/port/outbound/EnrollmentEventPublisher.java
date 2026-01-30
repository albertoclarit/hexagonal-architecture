package com.example.enrollment.application.port.outbound;

import com.example.enrollment.adapters.kafka.event.EnrollmentSuccessfulEvent;

public interface EnrollmentEventPublisher {
    void publishEnrollmentSuccessful(EnrollmentSuccessfulEvent event);
}
