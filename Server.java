import java.net.*;
import java.io.*;

public class Server {

    public static void main(String[] args) throws IOException {

        ServerSocket server = new ServerSocket(5000);

        System.out.println("Waiting for client...");

        Socket socket = server.accept();

        System.out.println("Client connected!");

        BufferedReader input = new BufferedReader(
            new InputStreamReader(socket.getInputStream())
        );

        PrintWriter output = new PrintWriter(
            socket.getOutputStream(), true
        );

       
        Thread receiver = new Thread(() -> {

            try {
                String message;

                while ((message = input.readLine()) != null) {

                    System.out.println("\nClient: " + message);

                    if (message.equalsIgnoreCase("exit")) {
                        break;
                    }

                    System.out.print("Server: ");
                }

            } catch (IOException e) {
                System.out.println("Connection closed.");
            }

        });

        receiver.start();

        
        BufferedReader keyboard = new BufferedReader(
            new InputStreamReader(System.in)
        );

        String message;

        while ((message = keyboard.readLine()) != null) {

            output.println(message);

            if (message.equalsIgnoreCase("exit")) {
                break;
            }
        }

        socket.close();
        server.close();
    }
}