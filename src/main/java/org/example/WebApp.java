package org.example;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class WebApp {

    private static final GradeCalculator calculator = new GradeCalculator();

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/", WebApp::handle);
        server.start();
        System.out.println("Server started on http://localhost:8080");
    }

    private static void handle(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();
        String result = "";

        if (query != null && query.startsWith("score=")) {
            try {
                int score = Integer.parseInt(query.substring(6));
                String passed = calculator.isPassed(score) ? "passed" : "failed";
                result = "<p class='result'>Score " + score + " = <b>" + calculator.getLetter(score)
                        + "</b> (" + passed + ")</p>";
            } catch (NumberFormatException e) {
                result = "<p class='error'>Please enter a number!</p>";
            } catch (IllegalArgumentException e) {
                result = "<p class='error'>" + e.getMessage() + "</p>";
            }
        }

        String html = """
                <!DOCTYPE html>
                <html>
                <head>
                    <meta charset="UTF-8">
                    <title>Grade Calculator</title>
                    <style>
                        body { font-family: Arial, sans-serif; background: #f0f4f8; text-align: center; padding-top: 80px; }
                        .box { background: white; display: inline-block; padding: 30px 50px; border-radius: 10px; box-shadow: 0 2px 10px #ccc; }
                        input { padding: 8px; font-size: 16px; width: 100px; }
                        button { padding: 8px 16px; font-size: 16px; background: #2d6cdf; color: white; border: none; border-radius: 5px; cursor: pointer; }
                        .result { font-size: 22px; color: #2a7a2a; }
                        .error { color: #c0392b; }
                    </style>
                </head>
                <body>
                    <div class="box">
                        <h1>Grade Calculator</h1>
                        <form>
                            <input type="number" name="score" placeholder="0-100" required>
                            <button type="submit">Calculate</button>
                        </form>
                        %s
                    </div>
                </body>
                </html>
                """.formatted(result);

        byte[] bytes = html.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        exchange.sendResponseHeaders(200, bytes.length);
        try (OutputStream out = exchange.getResponseBody()) {
            out.write(bytes);
        }
    }
}