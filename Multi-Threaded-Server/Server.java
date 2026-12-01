import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public void run() throws IOException {

        int port = 8010;
        ServerSocket socket = new ServerSocket(port);

        while (true) {

            System.out.println("Socket listening on port: " + port);
            Socket acceptedConnection = socket.accept();
            System.out.println(
                "Connection accepted from Client: "
                + acceptedConnection.getRemoteSocketAddress()
            );

            Thread thread = new Thread(() -> {
                try (
                    Socket client = acceptedConnection;
                    PrintWriter toClient = new PrintWriter(
                        client.getOutputStream(), true
                    );
                    BufferedReader fromClient = new BufferedReader(
                        new InputStreamReader(client.getInputStream())
                    )
                ) {
                    toClient.println("Hello from Server!!");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });
            thread.start();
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
