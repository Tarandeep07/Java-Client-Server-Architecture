import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {

    private final ExecutorService threadPool;

    public Server(int poolSize) {
        this.threadPool = Executors.newFixedThreadPool(poolSize);
    }

    public void handleClient(Socket clientSocket) {

        try (
            Socket socket = clientSocket;
            PrintWriter toClient = new PrintWriter(
                socket.getOutputStream(), true
            )
        ) {

            System.out.println(
                "Accepted Connection from Client: "
                + socket.getRemoteSocketAddress()
            );

            toClient.println("Hello from Server!!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        int port = 8010;
        int poolSize = 100;

        Server server = new Server(poolSize);

        try {
            ServerSocket serverSocket = new ServerSocket(port);

            System.out.println("Server Listening on port: " + port);

            while (true) {

                Socket clientSocket = serverSocket.accept();

                server.threadPool.execute(
                    () -> server.handleClient(clientSocket)
                );
            }

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            server.threadPool.shutdown();
        }
    }
}
