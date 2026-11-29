package com.medrdv.notification.events;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentCancelledEvent implements Serializable {
    private String eventId;
    private Long appointmentId;
    private Long patientId;
    private Long doctorId;
    private Long availabilityId;
    private String reason;
    private LocalDateTime timestamp;
}

