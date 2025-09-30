package org.example;

import io.javalin.Javalin;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.time.Instant;

public class Main {
    public static void main(String[] args) {
        int port = 7000;
        Javalin app = Javalin.create().start(port);
        System.out.println("Server started on port " + port);
        app.get("/hello", ctx -> ctx.result("Hello, Javalin!"));
        app.get("/status", ctx -> {
            ObjectMapper mapper = new ObjectMapper();
            ObjectNode json = mapper.createObjectNode();
            json.put("status", "ok");
            json.put("timestamp", Instant.now().toString());
            ctx.json(json);
        });
        app.post("/echo", ctx -> {
            ObjectMapper mapper = new ObjectMapper();
            ObjectNode requestJson = (ObjectNode) mapper.readTree(ctx.body());
            ObjectNode responseJson = mapper.createObjectNode();
            responseJson.put("mensagem", requestJson.path("mensagem").asText(""));
            ctx.json(responseJson);
        });
        app.get("/saudacao/{nome}", ctx -> {
            String nome = ctx.pathParam("nome");
            ObjectMapper mapper = new ObjectMapper();
            ObjectNode responseJson = mapper.createObjectNode();
            responseJson.put("mensagem", "Olá, " + nome + "!");
            ctx.json(responseJson);
        });
    }
}
