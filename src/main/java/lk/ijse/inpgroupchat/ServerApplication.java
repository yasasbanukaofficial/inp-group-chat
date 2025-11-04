package lk.ijse.inpgroupchat;

import lk.ijse.inpgroupchat.controller.ServerController;

public class ServerApplication {
    public static void main(String[] args) {
        ServerController serverController = new ServerController();
        serverController.enableConnection();
    }
}
