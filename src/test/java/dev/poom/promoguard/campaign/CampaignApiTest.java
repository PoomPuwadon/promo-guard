package dev.poom.promoguard.campaign;

// =====================================================================================
// AI-GENERATED: written by Claude (AI) for speed of development, reviewed by the author.
// =====================================================================================

import dev.poom.promoguard.TestcontainersConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Import;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.assertj.core.api.Assertions.assertThat;

/** Starts the real app on a random port and calls it over HTTP. */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Import(TestcontainersConfiguration.class)
class CampaignApiTest {

    @LocalServerPort
    int port;

    private final HttpClient http = HttpClient.newHttpClient();

    @Test
    void createThenGet() throws Exception {
        HttpResponse<String> created = post("""
                {"code":"API1","discountAmount":5000,"totalBudget":100000}""");
        assertThat(created.statusCode()).isEqualTo(201);

        HttpResponse<String> got = get("/api/campaigns/API1");
        assertThat(got.statusCode()).isEqualTo(200);
        assertThat(got.body()).contains("\"spent\":0", "\"remaining\":100000");
    }

    @Test
    void invalidInputIs400() throws Exception {
        HttpResponse<String> res = post("""
                {"code":"","discountAmount":-1,"totalBudget":0}""");
        assertThat(res.statusCode()).isEqualTo(400);
    }

    @Test
    void duplicateCodeIs409() throws Exception {
        String body = """
                {"code":"DUP1","discountAmount":100,"totalBudget":1000}""";
        assertThat(post(body).statusCode()).isEqualTo(201);
        assertThat(post(body).statusCode()).isEqualTo(409);
    }

    @Test
    void unknownCodeIs404() throws Exception {
        assertThat(get("/api/campaigns/NOPE").statusCode()).isEqualTo(404);
    }

    private HttpResponse<String> post(String json) throws Exception {
        HttpRequest req = HttpRequest.newBuilder(URI.create("http://localhost:" + port + "/api/campaigns"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();
        return http.send(req, HttpResponse.BodyHandlers.ofString());
    }

    private HttpResponse<String> get(String path) throws Exception {
        HttpRequest req = HttpRequest.newBuilder(URI.create("http://localhost:" + port + path)).GET().build();
        return http.send(req, HttpResponse.BodyHandlers.ofString());
    }
}
