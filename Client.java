import java.net.*;
import java.io.*;

public class Client {

    public static void main(String[] args) throws IOException {

        Socket socket = new Socket("127.0.0.1", 5000);

        System.out.println("Connected to server!");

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

                    System.out.println("\nServer: " + message);

                    System.out.print("You: ");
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
    }
}