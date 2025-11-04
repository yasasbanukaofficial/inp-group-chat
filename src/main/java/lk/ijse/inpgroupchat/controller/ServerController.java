package lk.ijse.inpgroupchat.controller;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerController {
    private Socket clientSocket;
    private DataOutputStream dataOutputStream;
    public void enableConnection() {
        new Thread(() -> {
            try (ServerSocket serverSocket = new ServerSocket(3000)) {
                while (true) {
                    clientSocket = serverSocket.accept();
                    DataOutputStream dOS = new DataOutputStream(clientSocket.getOutputStream());
                    new Thread(() -> handleMessages(clientSocket, dOS)).start();
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }).start();
    }

    private void handleMessages(Socket clientSocket, DataOutputStream dOS) {
        try {
            DataInputStream input = new DataInputStream(clientSocket.getInputStream());
            String username = input.readUTF();
            while (!clientSocket.isClosed()) {
                String msg = input.readUTF();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
