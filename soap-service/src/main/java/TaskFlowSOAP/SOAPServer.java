
package TaskFlowSOAP;

import jakarta.xml.ws.Endpoint;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpContext;
import com.sun.net.httpserver.Filter;
import com.sun.net.httpserver.HttpExchange;

import java.net.InetSocketAddress;
import java.io.IOException;

public class SOAPServer {

    public static void main(String[] args) {

        try {

            String url = "http://localhost:8082/TaskFlowSOAP";

            // Create HTTP server
            HttpServer server = HttpServer.create(
                    new InetSocketAddress("localhost", 8082),
                    0
            );

            // Create SOAP HTTP context
            HttpContext context =
                    server.createContext("/TaskFlowSOAP");

            // CORS Filter
            context.getFilters().add(new Filter() {

                @Override
                public String description() {
                    return "CORS Filter";
                }

                @Override
                public void doFilter(
                        HttpExchange exchange,
                        Chain chain
                ) throws IOException {

                    exchange.getResponseHeaders().set(
                            "Access-Control-Allow-Origin", "*"
                    );

                    exchange.getResponseHeaders().set(
                            "Access-Control-Allow-Methods",
                            "GET, POST, OPTIONS"
                    );

                    exchange.getResponseHeaders().set(
                            "Access-Control-Allow-Headers",
                            "Content-Type, SOAPAction, Authorization"
                    );

                    exchange.getResponseHeaders().set(
                            "Access-Control-Max-Age", "3600"
                    );

                    // Handle OPTIONS request
                    if ("OPTIONS".equalsIgnoreCase(
                            exchange.getRequestMethod())) {

                        exchange.sendResponseHeaders(204, -1);
                        exchange.close();
                        return;
                    }

                    chain.doFilter(exchange);
                }
            });

            // Publish SOAP service
            Endpoint endpoint = Endpoint.create(
                    new PlanificationTache()
            );

            endpoint.publish(context);

            // Start server
            server.start();

            System.out.println("=================================");
            System.out.println("TaskFlow SOAP Server Started!");
            System.out.println("=================================");
            System.out.println("SOAP URL : " + url);
            System.out.println("WSDL URL : " + url + "?wsdl");
            System.out.println("CORS : ENABLED");
            System.out.println("=================================");

        } catch (Exception e) {

            System.err.println("Error starting SOAP Server:");
            e.printStackTrace();

        }
    }
}
