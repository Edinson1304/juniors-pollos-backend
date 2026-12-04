package com.juniors.pollos.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.util.Map;

@RestController
@RequestMapping("/api/culqi")
@CrossOrigin(origins = "*")
public class CulqiController {

    @Value("${culqi.secret.key}")
    private String culqiSecretKey;

    private final RestClient restClient = RestClient.create();

    @PostMapping("/cobrar")
    public ResponseEntity<?> crearCargo(@RequestBody Map<String, Object> payload) {
        String tokenId = (String) payload.get("tokenId");
        String email = (String) payload.get("email");
        Object montoObj = payload.get("montoCentimos");

        if (tokenId == null || montoObj == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "Faltan tokenId o montoCentimos"));
        }

        int montoCentimos = Integer.parseInt(montoObj.toString());

        Map<String, Object> bodyCulqi = Map.of(
                "amount", montoCentimos,
                "currency_code", "PEN",
                "email", email != null ? email : "cliente@juniors.pe",
                "source_id", tokenId,
                "description", "Pedido Web Junior's Pollos & Parrillas"
        );

        try {
            Map<?, ?> respuesta = restClient.post()
                    .uri("https://api.culqi.com/v2/charges")
                    .contentType(MediaType.APPLICATION_JSON)
                    .header("Authorization", "Bearer " + culqiSecretKey)
                    .body(bodyCulqi)
                    .retrieve()
                    .body(Map.class);

            return ResponseEntity.ok(respuesta);

        } catch (RestClientResponseException e) {
            return ResponseEntity.status(e.getStatusCode()).body(Map.of(
                    "error", "Culqi rechazó el cargo",
                    "detalle", e.getResponseBodyAsString()
            ));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of(
                    "error", "Error interno al conectar con Culqi",
                    "detalle", e.getMessage()
            ));
        }
    }
}