package lk.ijse.inpgroupchat.controller;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ServerController {
    private Socket clientSocket;
    private final List<DataOutputStream> clientList = new CopyOnWriteArrayList<>();

    public void enableConnection() {
        new Thread(() -> {
            try (ServerSocket serverSocket = new ServerSocket(3000)) {
                displayMsg("Server Started on port 3000", "server");
                while (true) {
                    clientSocket = serverSocket.accept();
                    DataOutputStream dOS = new DataOutputStream(clientSocket.getOutputStream());
                    clientList.add(dOS);
                    new Thread(() -> clientHandler(clientSocket, dOS), "Client Handling Thread").start();
                }
            } catch (EOFException eo) {
                System.out.println("Client disconnected");
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        },"Connection Thread").start();
    }

    private void clientHandler(Socket clientSocket, DataOutputStream dOS) {
        String username = "";
        try {
            DataInputStream input = new DataInputStream(clientSocket.getInputStream());
            username = input.readUTF();
            broadcastMsg(username + " joined the conversation", "sys", dOS);
            while (!clientSocket.isClosed()) {
                String msg = input.readUTF();
                broadcastMsg(username + ": " + msg, "client", dOS);
            }
        } catch (EOFException eo) {
            broadcastMsg(username + " left the chat", "server", dOS);
            clientList.removeIf(clientDOS -> clientDOS == dOS);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Utility Methods
    private void broadcastMsg(String inputMsg, String sender, DataOutputStream senderOut) {
        displayMsg(inputMsg, sender);
        for (DataOutputStream d : clientList) {
            if (d == senderOut) continue;
            try {
                d.writeUTF(inputMsg);
                d.flush();
            } catch (IOException e) {
                clientList.remove(d);
                throw new RuntimeException(e);
            }
        }
    }

    private void displayMsg(String inputMsg, String sender) {
        if (sender.equals("client")) {
            System.out.println(inputMsg);
        } else if (sender.equals("server")) {
            System.out.println("[ " + inputMsg + " ]");
        } else {
            System.out.println("Connection Established: " + inputMsg);
        }
    }

}
