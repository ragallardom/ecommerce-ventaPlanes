package com.tnt.ventaplanes.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Compra {
    private Long idCompra;
    private String nombrePlan;
    private Integer valor;
    private String estado; // PENDIENTE, APROBADA, RECHAZADA
}