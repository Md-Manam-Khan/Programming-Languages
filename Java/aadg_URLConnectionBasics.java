import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;
import java.nio.charset.*;
public class aadg_URLConnectionBasics
{
    public static void main(String[] args)
    {
        try
        {
            HttpServer server;
            server = HttpServer.create(new InetSocketAddress(5051), 0);
            server.createContext("/hello", new HelloHandler());
            server.start();
            URL url;
            url = URI.create("http://localhost:5051/hello").toURL();
            HttpURLConnection getConn;
            getConn = (HttpURLConnection) url.openConnection();
            getConn.setRequestMethod("GET");
            System.out.println("GET status: " + getConn.getResponseCode());
            System.out.println("Content type: " + getConn.getContentType());
            BufferedReader reader;
            reader = new BufferedReader(new InputStreamReader(getConn.getInputStream()));
            System.out.println("GET body: " + reader.readLine());
            reader.close();
            getConn.disconnect();
            HttpURLConnection postConn;
            postConn = (HttpURLConnection) url.openConnection();
            postConn.setRequestMethod("POST");
            postConn.setDoOutput(true);
            OutputStream os;
            os = postConn.getOutputStream();
            os.write("Rafi".getBytes(StandardCharsets.UTF_8));
            os.close();
            System.out.println("POST status: " + postConn.getResponseCode());
            reader = new BufferedReader(new InputStreamReader(postConn.getInputStream()));
            System.out.println("POST body: " + reader.readLine());
            reader.close();
            postConn.disconnect();
            server.stop(0);
            System.out.println("Server stopped");
        }
        catch (IOException e)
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
