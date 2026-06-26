package dev.java10x.ItauJava10x.controller;

import dev.java10x.ItauJava10x.Estatisticas.EstatisticasProperties;
import dev.java10x.ItauJava10x.docs.EstatisticaControllerDoc;
import dev.java10x.ItauJava10x.dto.EstatisticaDTO;
import dev.java10x.ItauJava10x.service.TransacaoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Clock;
import java.time.OffsetDateTime;

@Slf4j
@RestController
@RequestMapping("/estatistica")
public class EstatisticasController implements EstatisticaControllerDoc {

    private final EstatisticasProperties estatisticasProperties;
    private final TransacaoRepository transacaoRepository;
    private final Clock clock;

    public EstatisticasController(
            EstatisticasProperties estatisticasProperties,
            TransacaoRepository transacaoRepository,
            Clock clock
    ) {
        this.estatisticasProperties = estatisticasProperties;
        this.transacaoRepository = transacaoRepository;
        this.clock = clock;
    }

    @GetMapping
    @Override
    public ResponseEntity<EstatisticaDTO> estatistica() {
        log.info("Calculando estatisticas dos ultimos {} segundos", estatisticasProperties.segundos());

        final var horaInicial = OffsetDateTime
                .now(clock)
                .minusSeconds(estatisticasProperties.segundos());

        return ResponseEntity.ok(transacaoRepository.estatistica(horaInicial));
    }

}
