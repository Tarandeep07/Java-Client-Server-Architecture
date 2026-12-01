import java.io.*;
import java.net.*;

public class Server {

    public void run() throws IOException {

        int port = 8010;
        ServerSocket socket = new ServerSocket(port);

        while (true) {
            try {
                System.out.println("Socket listening on Port: " + port);
                Socket acceptedConnection = socket.accept();
                System.out.println(
                    "Connection accepted from Client: "
                    + acceptedConnection.getRemoteSocketAddress()
                );

                try (
                    Socket client = acceptedConnection;
                    PrintWriter toClient = new PrintWriter(
                        client.getOutputStream(), true
                    );
                    BufferedReader fromClient = new BufferedReader(
                        new InputStreamReader(client.getInputStream())
                    )
                ) {
                    toClient.println("Hello from Server");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        Server server = new Server();

        try {
            server.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
