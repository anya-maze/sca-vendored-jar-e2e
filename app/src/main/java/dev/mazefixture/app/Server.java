package dev.mazefixture.app;

import com.sun.net.httpserver.HttpServer;
import dev.mazefixture.audit.AuditTrail;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

/** Answers GET /orders and writes an audit line that holds a request header. */
public final class Server {
    private Server() {}

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/orders", exchange -> {
            String actor = exchange.getRequestHeaders().getFirst("X-Actor");
            AuditTrail.record(actor, "list-orders");
            byte[] body = "[]".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, body.length);
            exchange.getResponseBody().write(body);
            exchange.close();
        });
        server.start();
    }
}
