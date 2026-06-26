package dev.java10x.ItauJava10x.Estatisticas;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "estatistica")
public record EstatisticasProperties (
        @NotNull
        @Positive(message = "O valor configurado para estatistica.segundos deve ser maior que zero")
        Integer segundos){
}
