package dev.java10x.ItauJava10x.service;

import dev.java10x.ItauJava10x.dto.TransacaoRequest;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.OffsetDateTime;

@Service
public class TransacaoService {

    private final Clock clock;

    public TransacaoService(Clock clock) {
        this.clock = clock;
    }

    public void validarTransacao(TransacaoRequest transacaoRequest) {
        if (transacaoRequest.getValor().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Transacao nao pode ter valor negativo");
        }

        if (transacaoRequest.getDataHora().isAfter(OffsetDateTime.now(clock))) {
            throw new IllegalArgumentException("Transacao nao pode acontecer no futuro");
        }
    }

}
