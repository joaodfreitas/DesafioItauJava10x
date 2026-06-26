package dev.java10x.ItauJava10x;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ItauJava10xApplicationTests {

    private static final Instant AGORA = Instant.parse("2026-06-26T15:00:00Z");

    @LocalServerPort
    private int port;

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final HttpClient httpClient = HttpClient.newHttpClient();

    @BeforeEach
    void limparTransacoes() throws Exception {
        deleteTransacoes();
    }

    @Test
    void deveAceitarTransacaoValida() throws Exception {
        HttpResponse<String> response = postTransacao("""
                {
                    "valor": 123.45,
                    "dataHora": "2026-06-26T11:59:50-03:00"
                }
                """);

        assertThat(response.statusCode()).isEqualTo(201);
        assertThat(response.body()).isBlank();
    }

    @Test
    void deveRejeitarTransacaoComValorNegativo() throws Exception {
        HttpResponse<String> response = postTransacao("""
                {
                    "valor": -1.00,
                    "dataHora": "2026-06-26T11:59:50-03:00"
                }
                """);

        assertThat(response.statusCode()).isEqualTo(422);
        assertThat(response.body()).isBlank();
    }

    @Test
    void deveRejeitarTransacaoNoFuturo() throws Exception {
        HttpResponse<String> response = postTransacao("""
                {
                    "valor": 10.00,
                    "dataHora": "2026-06-26T12:01:00-03:00"
                }
                """);

        assertThat(response.statusCode()).isEqualTo(422);
        assertThat(response.body()).isBlank();
    }

    @Test
    void deveRetornarBadRequestQuandoJsonForInvalido() throws Exception {
        HttpResponse<String> response = postTransacao("""
                {
                    "valor": 10.00,
                    "dataHora":
                }
                """);

        assertThat(response.statusCode()).isEqualTo(400);
        assertThat(response.body()).isBlank();
    }

    @Test
    void deveApagarTodasAsTransacoes() throws Exception {
        postTransacao("""
                {
                    "valor": 10.00,
                    "dataHora": "2026-06-26T11:59:50-03:00"
                }
                """);

        HttpResponse<String> deleteResponse = deleteTransacoes();
        Map<String, Object> estatisticas = getEstatisticas();

        assertThat(deleteResponse.statusCode()).isEqualTo(200);
        assertThat(deleteResponse.body()).isBlank();
        assertThat(estatisticas)
                .containsEntry("count", 0)
                .containsEntry("sum", 0.0)
                .containsEntry("avg", 0.0)
                .containsEntry("min", 0.0)
                .containsEntry("max", 0.0);
    }

    @Test
    void deveCalcularEstatisticasDosUltimosSessentaSegundos() throws Exception {
        postTransacao("""
                {
                    "valor": 10.00,
                    "dataHora": "2026-06-26T11:59:50-03:00"
                }
                """);
        postTransacao("""
                {
                    "valor": 20.00,
                    "dataHora": "2026-06-26T11:59:40-03:00"
                }
                """);
        postTransacao("""
                {
                    "valor": 999.00,
                    "dataHora": "2026-06-26T11:58:00-03:00"
                }
                """);

        Map<String, Object> estatisticas = getEstatisticas();

        assertThat(estatisticas)
                .containsEntry("count", 2)
                .containsEntry("sum", 30.0)
                .containsEntry("avg", 15.0)
                .containsEntry("min", 10.0)
                .containsEntry("max", 20.0);
    }

    private HttpResponse<String> postTransacao(String json) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder(uri("/transacao"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        return httpClient.send(request, HttpResponse.BodyHandlers.ofString());
    }

    private HttpResponse<String> deleteTransacoes() throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder(uri("/transacao"))
                .DELETE()
                .build();

        return httpClient.send(request, HttpResponse.BodyHandlers.ofString());
    }

    private Map<String, Object> getEstatisticas() throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder(uri("/estatistica"))
                .GET()
                .build();
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        assertThat(response.statusCode()).isEqualTo(200);
        return objectMapper.readValue(response.body(), Map.class);
    }

    private URI uri(String path) {
        return URI.create("http://localhost:" + port + path);
    }

    @TestConfiguration
    static class ClockTestConfiguration {

        @Bean
        @Primary
        Clock fixedClock() {
            return Clock.fixed(AGORA, ZoneOffset.UTC);
        }

    }

}
