import java.io.*;
import java.net.*;

public class ClientHandler implements Runnable {
    private Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        ) {
            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                String[] credenziali = inputLine.split(",");
                String username = credenziali[0];
                String password = credenziali[1];

                if (verificaLogin(username, password)) {
                    out.println("Login riuscito!");
                    double massa = Double.parseDouble(in.readLine());
                    double massaMolare = Double.parseDouble(in.readLine());

                    if (massaMolare != 0) {
                        double moli = massa / massaMolare;
                        out.println("Il numero di moli è: " + moli);
                    } else {
                        out.println("Errore: la massa molare non può essere zero.");
                    }
                } else {
                    out.println("Credenziali errate");
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                System.out.println("Errore nella chiusura del socket: " + e.getMessage());
            }
        }
    }

    private boolean verificaLogin(String username, String password) {
        if ("focaccia".equals(username) && "deliziosa72".equals(password)) {
            return true;
        } else if ("focaccio".equals(username) && "delizioso27".equals(password)) {
            return true;
        }
        return false;
    }
}