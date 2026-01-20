import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        final String hostname = "127.0.0.1";
        final int port = 12345;
        try (Socket socket = new Socket(hostname, port)) {
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            Scanner scanner = new Scanner(System.in);

            System.out.println("Connesso al server sulla porta: " + socket.getPort());

            System.out.print("Nome utente: ");
            String username = scanner.nextLine();
            System.out.print("Password: ");
            String password = scanner.nextLine();
            out.println(username + "," + password);

            String response = in.readLine();
            System.out.println(response);

            if ("Login riuscito!".equals(response)) {
                System.out.print("Inserisci la massa (in grammi): ");
                double massa = scanner.nextDouble();
                System.out.print("Inserisci la massa molare (in g/mol): ");
                double massaMolare = scanner.nextDouble();

                out.println(massa);
                out.println(massaMolare);

                String result = in.readLine();
                System.out.println(result);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}