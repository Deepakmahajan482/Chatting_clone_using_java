import java.awt.*;
import java.io.*;
import java.net.*;
import java.sql.*;

public class Client {
    public static void main(String[] args) {
        String hostname ="127.0.0.1";  // your  IP

        int port = 5000;
        projecct p = new projecct("Deepak");
       new ServerJdbc("client",p);
        // connecting to server
        try {
            Socket socket = new Socket(hostname, port);

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true); // autoFlush

            // Thread to read server messages
            new Thread(() -> {
                try {
                    String msg;
                    while ((msg = in.readLine()) != null) {
                        if (msg.equalsIgnoreCase("exit")) {
                            p.t1.append("Server disconnected!\n");
                            break;
                        }
                        p.t1.append("Deepak : " + msg + "\n");
                        new ServerJdbc("You : " + msg,"server");
                        new ServerJdbc("Deepak : "+msg,"client");

                    }
                } catch (IOException e) {
                    p.t1.append("Connection closed.\n");
                }
            }).start();

            // ActionListeners for Send button and Enter key
            p.sendBtn.addActionListener(e -> sendMessage(p, out, socket));
            p.chat.addActionListener(e -> sendMessage(p, out, socket));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void sendMessage(projecct p, PrintWriter out, Socket socket) {
        String msg = p.fetchMessage();
        if (msg != null) {
            out.println(msg); // send to server
            if (msg.equalsIgnoreCase("exit")) {
                p.t1.append("Client closed connection!\n");
                try { socket.close(); } catch (IOException ex) { ex.printStackTrace(); }
            }
        }
    }
}
