package dev.java10x.ItauJava10x.controller;

import dev.java10x.ItauJava10x.dto.TransacaoRequest;
import dev.java10x.ItauJava10x.docs.TransacaoControllerDoc;
import dev.java10x.ItauJava10x.service.TransacaoRepository;
import dev.java10x.ItauJava10x.service.TransacaoService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/transacao")
public class TransacoesController implements TransacaoControllerDoc {

    private final TransacaoService transacaoService;
    private final TransacaoRepository transacaoRepository;

    public TransacoesController(TransacaoService transacaoService, TransacaoRepository transacaoRepository) {
        this.transacaoService = transacaoService;
        this.transacaoRepository = transacaoRepository;
    }

    @PostMapping
    @Override
    public ResponseEntity<Void> adicionar(@Valid @RequestBody TransacaoRequest transacaoRequest) {
        transacaoService.validarTransacao(transacaoRequest);
        transacaoRepository.salvarDados(transacaoRequest);

        log.info("Transacao salva com sucesso");
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping
    @Override
    public ResponseEntity<Void> deletar() {
        transacaoRepository.deletarDados();
        log.info("Todas as transacoes foram removidas");

        return ResponseEntity.ok().build();
    }

}
