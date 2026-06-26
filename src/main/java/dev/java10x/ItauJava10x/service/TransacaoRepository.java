package dev.java10x.ItauJava10x.service;

import dev.java10x.ItauJava10x.dto.EstatisticaDTO;
import dev.java10x.ItauJava10x.dto.TransacaoRequest;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class TransacaoRepository {

    private final List<TransacaoRequest> listaDeTransacoes = new CopyOnWriteArrayList<>();



    public void salvarDados(TransacaoRequest transacaoRequest){
        listaDeTransacoes.add(transacaoRequest);

    }
    public void deletarDados() {
        listaDeTransacoes.clear();
    }

    public EstatisticaDTO estatistica(OffsetDateTime horaInicial){
        final var summary = listaDeTransacoes.stream()
                .filter(t ->
                        t.getDataHora().isAfter(horaInicial) || t.getDataHora().isEqual(horaInicial)
                        ).mapToDouble(t -> t.getValor().doubleValue())
                        .summaryStatistics();

        if (summary.getCount() == 0) {
            return new EstatisticaDTO(0, 0.0, 0.0, 0.0, 0.0);
        }

        return new EstatisticaDTO(
                summary.getCount(),
                summary.getSum(),
                summary.getAverage(),
                summary.getMin(),
                summary.getMax()
                );
    }



}
