package com.example.ia_cs.dataTransferObjects.AppointmentControllerDTOs;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class RescheduledAppointmentDTO {

    LocalDateTime oldDateTime;
    LocalDateTime newDateTime;
    String doctorName;
    long doctorID;
    long patientID;
}
