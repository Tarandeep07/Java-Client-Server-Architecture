import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {

    public void run() throws UnknownHostException, IOException {

        int port = 8010;
        InetAddress address = InetAddress.getByName("localhost");

        for (int i = 0; i < 100; i++) {

            Thread thread = new Thread(() -> {

                try (
                    Socket socket = new Socket(address, port);
                    PrintWriter toServer = new PrintWriter(
                        socket.getOutputStream(), true
                    );
                    BufferedReader fromServer = new BufferedReader(
                        new InputStreamReader(socket.getInputStream())
                    )
                ) {

                    toServer.println("Hello from Client!!");
                    String line = fromServer.readLine();
                    System.out.println("Message from Server: " + line);

                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
            thread.start();
        }
    }

    public static void main(String[] args) {
        Client client = new Client();

        try {
            client.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
