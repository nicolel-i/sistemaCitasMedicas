package com.example.sistemaCitaMedicas.dto;

import lombok.Data;

@Data
public class CitaMedicaUpdateDTO {
    private String fecha;  // Nueva fecha de la cita
    private String hora;   // Nueva hora de la cita
    private String motivo; // Nuevo motivo de la cita
}
