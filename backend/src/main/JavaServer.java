package backend.src.main;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

/**
 * Why this file exists:
 * This is the primary backbone execution engine of our backend application. It spins up an 
 * embedded HTTP server listening on port 8050. It captures API requests from our premium 
 * glassmorphism frontend interface and routes them appropriately.
 */
public class JavaServer {

    public static void main(String[] args) {
        try {
            // Instantiate an HTTP server bound to port 8050 on your local system
            HttpServer server = HttpServer.create(new InetSocketAddress(8050), 0);
            
            // Set up our API routes (endpoints)
            // This route handles checking server health status
            server.createContext("/api/status", new StatusHandler());
            
            // This route handles simulated login validations
            server.createContext("/api/login", new LoginHandler());

            // Defines the execution thread environment (null default executor handles requests sequentially)
            server.setExecutor(null);
            
            System.out.println("=================================================");
            System.out.println("🚀 SMART STUDY PLANNER BACKEND SERVER STARTED!");
            System.out.println("   Listening on address: http://localhost:8050");
            System.out.println("   Active endpoints: /api/status , /api/login");
            System.out.println("=================================================");
            
            // Start listening for web traffic!
            server.start();

        } catch (IOException e) {
            System.err.println("❌ Failed to initiate server engine: " + e.getMessage());
        }
    }

    // ========================================================================
    // ENDPOINT HANDLERS (Internal Helper Classes implementing HttpHandler)
    // ========================================================================

    /**
     * Handles calls to http://localhost:8050/api/status
     */
    static class StatusHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            // Apply CORS (Cross-Origin Resource Sharing) headers so modern web browsers don't block the request
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
            exchange.getResponseHeaders().add("Content-Type", "application/json");

            // Define our raw success response payload
            String jsonResponse = "{\"status\":\"ONLINE\",\"message\":\"Smart Study Planner Engine running flawlessly.\"}";
            byte[] responseBytes = jsonResponse.getBytes(StandardCharsets.UTF_8);

            // Send back HTTP Status Code 200 (OK) along with the content size lengths
            exchange.sendResponseHeaders(200, responseBytes.length);
            
            // Write payload data out to the response stream channel
            OutputStream os = exchange.getResponseBody();
            os.write(responseBytes);
            os.close(); // Clean up stream memory buffers
        }
    }

    /**
     * Handles calls to http://localhost:8050/api/login
     */
    static class LoginHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            // Enable global communication permissions (CORS alignment)
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
            exchange.getResponseHeaders().add("Content-Type", "application/json");

            // Handle pre-flight check requests sent by some modern web browsers safely
            if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            // Simple mock response profile validating login operations directly
            String jsonResponse = "{\"success\":true,\"message\":\"Authentication interface initialized cleanly.\"}";
            byte[] responseBytes = jsonResponse.getBytes(StandardCharsets.UTF_8);

            exchange.sendResponseHeaders(200, responseBytes.length);
            OutputStream os = exchange.getResponseBody();
            os.write(responseBytes);
            os.close();
        }
    }
}