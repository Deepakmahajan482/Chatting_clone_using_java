import java.io.*;
import java.net.*;
import java.sql.*;

public class Server {
    public static void main(String[] args) {
        int port = 5000;

        projecct p = new projecct("Rahul");

        new ServerJdbc("server", p);
    // creating server socket
        try {
            ServerSocket serverSocket = new ServerSocket(port);
            p.t1.append("Server started. Waiting for client...\n");
// as this is a tcp so this is connection oriented
            Socket socket = serverSocket.accept();
            p.t1.append("Client connected!\n");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true); // autoFlush

            // Thread for reading messages from client
            new Thread(() -> {
                try {
                    String msg;
                    while ((msg = in.readLine()) != null) {
                        if (msg.equalsIgnoreCase("exit")) {
                            p.t1.append("Client disconnected!\n");
                            break;
                        }
                        p.t1.append("Rahul : " + msg + "\n");
                        new ServerJdbc("Rahul : " + msg, "server");
                        new ServerJdbc("You : " + msg, "client");
                    }
                } catch (IOException e) {
                    p.t1.append("Connection closed.\n");
                }
            }).start();

            // ActionListeners for Send button and Enter key
            p.sendBtn.addActionListener(e -> sendMessage(p, out, socket, serverSocket));
            p.chat.addActionListener(e -> sendMessage(p, out, socket, serverSocket));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void sendMessage(projecct p, PrintWriter out, Socket socket, ServerSocket serverSocket) {
        String msg = p.fetchMessage(); // thread-safe fetch
        if (msg != null) {
            out.println(msg); // send to client
            if (msg.equalsIgnoreCase("exit")) {
                p.t1.append("Server closed connection!\n");
                try {
                    socket.close();
                    serverSocket.close();
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        }
    }
}
