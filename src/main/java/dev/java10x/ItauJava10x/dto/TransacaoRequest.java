package dev.java10x.ItauJava10x.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransacaoRequest {

    @NotNull(message = "O valor é obrigatório")
    @DecimalMin(value = "0.0")
    private BigDecimal valor;
    @NotNull (message = "A data e hora são obrigatórias")
    private OffsetDateTime dataHora;


}

