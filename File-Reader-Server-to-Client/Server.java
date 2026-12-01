import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {

    private final ExecutorService threadpool;

    public Server(int poolSize) {
        this.threadpool = Executors.newFixedThreadPool(poolSize);
    }

    public String read() throws IOException {

        StringBuilder content = new StringBuilder();

        try (
            BufferedReader br = new BufferedReader(
                new FileReader("data.txt")
            )
        ) {

            String line;

            while ((line = br.readLine()) != null) {
                content.append(line).append("\n");
            }
        }

        return content.toString();
    }

    public void handleClient() throws IOException {

        int port = 8010;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            while (true) {

                System.out.println("Socket Listening on port: " + port);
                Socket clientSocket = serverSocket.accept();
                System.out.println(
                    "Connection accepted from Client: "
                    + clientSocket.getRemoteSocketAddress()
                );

                threadpool.execute(() -> {

                    try (
                        Socket socket = clientSocket;
                        PrintWriter toClient = new PrintWriter(
                            socket.getOutputStream(), true
                        )
                    ) {
                        String file = read();
                        toClient.print(file);

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
            }

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            threadpool.shutdown();
        }
    }

    public static void main(String[] args) {
        int poolSize = 100;

        Server server = new Server(poolSize);

        try {
            server.handleClient();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
