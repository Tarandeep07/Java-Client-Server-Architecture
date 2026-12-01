import java.io.*;
import java.net.*;

public class Client {

    public void run() throws UnknownHostException, IOException {

        int port = 8010;
        InetAddress address = InetAddress.getByName("localhost");
        try (
            Socket socket = new Socket(address, port);
            BufferedReader fromServer = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            )
        ) {
            String line = fromServer.readLine();
            System.out.println("Response from the Server is: " + line);
        }
    }

    public static void main(String[] args) {
        Client client = new Client();

        for (int i = 0; i < 10; i++) {
            Thread thread = new Thread(() -> {
                try {
                    client.run();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
            thread.start();
        }
    }
}
