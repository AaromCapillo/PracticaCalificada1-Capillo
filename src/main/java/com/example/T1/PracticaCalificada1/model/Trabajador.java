package com.example.T1.PracticaCalificada1.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Trabajador {
    private Integer id;
    private String nombres;
    private String apellidos;
    private String cargo;
    private Double salario;
    private String estado;
}
