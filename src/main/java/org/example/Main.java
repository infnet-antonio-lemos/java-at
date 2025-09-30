package org.example;

import io.javalin.Javalin;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.time.Instant;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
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
    }
}
