import java.io.*;
import java.net.*;
public class aadf_SocketBasics
{
    public static void main(String[] args)
    {
        try
        {
            ServerSocket server;
            server = new ServerSocket(5050);
            Thread serverThread;
            serverThread = new Thread(new EchoServer(server));
            serverThread.start();
            Socket client;
            client = new Socket("localhost", 5050);
            PrintWriter out;
            BufferedReader in;
            out = new PrintWriter(client.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(client.getInputStream()));
            out.println("Hello server");
            System.out.println("Server replied: " + in.readLine());
            out.println("How are you?");
            System.out.println("Server replied: " + in.readLine());
            client.close();
            serverThread.join();
            server.close();
            System.out.println("Both sides have closed");
        }
        catch (IOException | InterruptedException e)
        {
            System.out.println("A network exception occurred: " + e.getMessage());
        }
    }
}
class EchoServer implements Runnable
{
    ServerSocket server;
    EchoServer(ServerSocket server)
    {
        this.server = server;
    }
    public void run()
    {
        try
        {
            Socket connection;
            connection = server.accept();
            System.out.println("Server: a client connected");
            BufferedReader in;
            PrintWriter out;
            in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            out = new PrintWriter(connection.getOutputStream(), true);
            String line;
            line = in.readLine();
            while (line != null)
            {
                System.out.println("Server received: " + line);
                out.println("Echo: " + line);
                line = in.readLine();
            }
            connection.close();
            System.out.println("Server: the client disconnected");
        }
        catch (IOException e)
        {
            System.out.println("The server hit an IO exception");
        }
    }
}
