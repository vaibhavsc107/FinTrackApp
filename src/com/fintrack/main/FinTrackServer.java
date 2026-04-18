package com.fintrack.main;
import com.sun.net.httpserver.*;
import java.io.*;
import java.net.InetSocketAddress;

public class FinTrackServer {
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8000), 0);
        server.createContext("/api/data", (exchange) -> {
            // Simulated JSON data (Next step: Pull from SQL using JDBC)
            String response = "{\"income\": 50000.0, \"expense\": 12500.0}";
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, response.length());
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        });
        System.out.println("Backend Engine started at http://localhost:8000/api/data");
        server.start();
    }
}