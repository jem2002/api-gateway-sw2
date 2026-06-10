package com.gateway.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.support.ServerWebExchangeUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import org.springframework.web.server.ServerWebExchange; // 👈 Este es el import nativo y reactivo


@RestController
public class FallbackController {

    @GetMapping("/fallback/nodo-caido")
    public ResponseEntity<Map<String, String>> gestionarNodoCaido(ServerWebExchange exchange) {

        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("status", "ERROR");
        respuesta.put("message", "Servicio interrumpido. El Nodo está fuera de línea.");

        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(respuesta);
    }
}