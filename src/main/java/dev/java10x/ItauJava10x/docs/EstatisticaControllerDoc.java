package dev.java10x.ItauJava10x.docs;

import dev.java10x.ItauJava10x.dto.EstatisticaDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

@Tag(
        name = "Estatisticas",
        description = "Endpoint para consultar estatisticas das transacoes recentes"
)
public interface EstatisticaControllerDoc {

    @Operation(
            summary = "Consultar estatisticas",
            description = "Calcula count, sum, avg, min e max das transacoes dentro da janela configurada."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Estatisticas calculadas com sucesso",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = EstatisticaDTO.class)
                    )
            )
    })
    ResponseEntity<EstatisticaDTO> estatistica();

}
