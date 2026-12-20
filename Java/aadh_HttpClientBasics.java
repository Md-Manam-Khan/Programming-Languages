import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;
import java.net.http.*;
import java.nio.charset.*;
import java.util.concurrent.*;
public class aadh_HttpClientBasics
{
    public static void main(String[] args)
    {
        try
        {
            HttpServer server;
            server = HttpServer.create(new InetSocketAddress(5052), 0);
            server.createContext("/hello", new HelloHandler());
            server.start();
            HttpClient client;
            client = HttpClient.newHttpClient();
            HttpRequest getRequest;
            getRequest = HttpRequest.newBuilder(URI.create("http://localhost:5052/hello")).GET().build();
            HttpResponse<String> getResponse;
            getResponse = client.send(getRequest, HttpResponse.BodyHandlers.ofString());
            System.out.println("GET status: " + getResponse.statusCode());
            System.out.println("GET body: " + getResponse.body());
            System.out.println("Content type: " + getResponse.headers().firstValue("Content-Type").orElse("none"));
            HttpRequest postRequest;
            postRequest = HttpRequest.newBuilder(URI.create("http://localhost:5052/hello")).POST(HttpRequest.BodyPublishers.ofString("Tanvir")).build();
            HttpResponse<String> postResponse;
            postResponse = client.send(postRequest, HttpResponse.BodyHandlers.ofString());
            System.out.println("POST status: " + postResponse.statusCode());
            System.out.println("POST body: " + postResponse.body());
            CompletableFuture<String> future;
            future = client.sendAsync(getRequest, HttpResponse.BodyHandlers.ofString()).thenApply(HttpResponse::body);
            System.out.println("Async body: " + future.join());
            server.stop(0);
            System.out.println("Server stopped");
        }
        catch (IOException | InterruptedException e)
        {
            System.out.println("A network exception occurred: " + e.getMessage());
        }
    }
}
class HelloHandler implements HttpHandler
{
    public void handle(HttpExchange exchange) throws IOException
    {
        String reply;
        if (exchange.getRequestMethod().equals("POST"))
        {
            String name;
            name = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            reply = "Hello, " + name + "! (from POST)";
        }
        else
        {
            reply = "Hello from the server (from GET)";
        }
        byte[] bytes;
        bytes = reply.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().add("Content-Type", "text/plain");
        exchange.sendResponseHeaders(200, bytes.length);
        OutputStream os;
        os = exchange.getResponseBody();
        os.write(bytes);
        os.close();
    }
}
