import java.io.*;
import java.net.*;

public class Client {

    public void run() throws UnknownHostException, IOException {

        int port = 8010;
        InetAddress address = InetAddress.getByName("localhost");
        try (
            Socket socket = new Socket(address, port);
            PrintWriter toServer = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader fromServer = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            )
        ) {
            toServer.println("Hello from the Client");
            String line = fromServer.readLine();
            System.out.println("Response from the Server is: " + line);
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
