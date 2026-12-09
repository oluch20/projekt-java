package client;

import java.io.*;
import java.net.*;

public class Client {

    private Socket s = null;
    private BufferedReader in = null;
    private DataOutputStream out = null;

    public Client(String addr, int port) {

        try {
            // Establish connection
            s = new Socket(addr, port);
            System.out.println("Połączono");

            // Read input from terminal
            in = new BufferedReader(
                    new InputStreamReader(System.in));

            // Send data to server
            out = new DataOutputStream(s.getOutputStream());
            DataInputStream odpowiedz = new DataInputStream(s.getInputStream());
            

            System.out.print("Podaj login: ");
            String login = in.readLine();

            System.out.print("Podaj hasło: ");
            String haslo = in.readLine();

            if (login == null || haslo == null) {
                return;
            }

            out.writeUTF(login);
            out.writeUTF(haslo);
            out.flush();

            if (!odpowiedz.readBoolean()) {
                System.out.println("Logowanie nie powiodło się.");
                return;
            }

            System.out.println("Zalogowano.");

            // Tutaj zaczyna się dotychczasowa pętla wysyłania poleceń.

            

            String m = "";

            // Send messages until "Over" is entered
            while (!m.equals("Koniec")) {
                m = in.readLine();
                out.writeUTF(m);
            }
        } catch (UnknownHostException e) {
            System.out.println(e);
        } catch (IOException e) {
            System.out.println(e);
        } finally {
            try {
                if (in != null) {
                    in.close();
                }

                if (out != null) {
                    out.close();
                }

                if (s != null) {
                    s.close();
                }
            } catch (IOException e) {
                System.out.println(e);
            }
        }
    }

    public static void main(String[] args) {
        new Client("127.0.0.1", 5000);
    }
}