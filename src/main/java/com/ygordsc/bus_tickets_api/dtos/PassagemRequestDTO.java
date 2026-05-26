package com.ygordsc.bus_tickets_api.dtos;

import lombok.*;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PassagemRequestDTO {
    private String passageiro;
    private Integer assento;
    private String origem;
    private String destino;
    private LocalDate data;
}
