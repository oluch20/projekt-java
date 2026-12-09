package server;

import java.net.*;

import model.Konto;

import java.io.*;

public class Server {

    // Initialize socket and input stream
    private Socket s = null;
    private ServerSocket ss = null;
    private DataInputStream in = null;
    public String pomocnicza;
    public String pomocnicza2;

    // Constructor with port
    public Server(int port) {

        // Starts server and waits for a connection
        try {
            ss = new ServerSocket(port);
            System.out.println("Serwer wystartował");

            System.out.println("Oczekuję na połączenie ...");

            s = ss.accept();
            System.out.println("Połączenie ustanowine");
            System.out.println("Podaj login:");

            // Takes input from the client socket
            in = new DataInputStream(
                    new BufferedInputStream(s.getInputStream()));

            DataOutputStream out = new DataOutputStream(s.getOutputStream());
            SerwisAukcji serwisAukcji = new SerwisAukcji();

            String login = in.readUTF();
            String haslo = in.readUTF();

            Konto zalogowaneKonto = serwisAukcji.zaloguj(login, haslo);
            out.writeBoolean(zalogowaneKonto != null);
            out.flush();

            if (zalogowaneKonto == null) {
                System.out.println("zalogowano");
                s.close();
                return;
            }

            // Tutaj zaczyna się pętla poleceń.
            // Login do operacji na aukcjach pobieraj z zalogowaneKo
            // nto.getLogin().

            String m = "";

            // Reads message from client until "Over" is sent
            while (!m.equals("Koniec")) {
                try {
                    m = in.readUTF();
                    System.out.println(m);

                } catch (IOException i) {
                    System.out.println(i);
                }
            }
            System.out.println("Zamykanie połączenia");

            // Close connection
            s.close();
            in.close();
        } catch (IOException i) {
            System.out.println(i);
        }
    }

    public static void main(String args[]) {
        

        Server s = new Server(5000);

    }
}