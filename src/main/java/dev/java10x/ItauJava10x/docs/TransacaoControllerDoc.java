package dev.java10x.ItauJava10x.docs;

import dev.java10x.ItauJava10x.dto.TransacaoRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

@Tag(
        name = "Transacoes",
        description = "Endpoints para registrar e limpar transacoes"
)
public interface TransacaoControllerDoc {

    @Operation(
            summary = "Registrar transacao",
            description = "Recebe uma transacao valida, armazena em memoria e retorna 201 sem corpo."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Transacao aceita e registrada", content = @Content),
            @ApiResponse(responseCode = "400", description = "JSON invalido ou requisicao malformada", content = @Content),
            @ApiResponse(responseCode = "422", description = "Transacao invalida para as regras de negocio", content = @Content)
    })
    ResponseEntity<Void> adicionar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Dados da transacao",
                    required = true,
                    content = @Content(schema = @Schema(implementation = TransacaoRequest.class))
            )
            @Valid @RequestBody TransacaoRequest transacaoRequest
    );

    @Operation(
            summary = "Limpar transacoes",
            description = "Remove todas as transacoes armazenadas em memoria."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Transacoes removidas com sucesso", content = @Content)
    })
    ResponseEntity<Void> deletar();

}
