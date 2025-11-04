package lk.ijse.inpgroupchat.controller;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.URL;
import java.util.ResourceBundle;

public class ClientController implements Initializable {
    public Label statusMsg;
    public TextField txtUsername;
    public Button btnConnect;
    public ScrollPane scrollPane;
    public VBox messagesVBox;
    public TextField txtMessage;
    public Button btnSend;
    public TextField txtServerIP;

    private Socket clientSocket;
    private DataInputStream dIS;
    private DataOutputStream dOS;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Platform.runLater(()->{
            Stage stage = (Stage) txtServerIP.getScene().getWindow();
            stage.setOnCloseRequest(event -> {
                disconnect();
            });
        });
    }

    // UI Methods
    @FXML
    public void connectServer(ActionEvent actionEvent) {
        new Thread(() -> {
            try {
                if (txtUsername.getText().isEmpty() || txtServerIP.getText().isEmpty()) {
                    Platform.runLater(() -> new Alert(Alert.AlertType.ERROR, "Invalid username or IP address").show());
                    return;
                }
                if (clientSocket == null || clientSocket.isClosed()) {
                    clientSocket = new Socket(txtServerIP.getText(), 3000);
                    dIS = new DataInputStream(clientSocket.getInputStream());
                    dOS = new DataOutputStream(clientSocket.getOutputStream());

                    dOS.writeUTF(txtUsername.getText());
                    dOS.flush();

                    new Thread(() -> handleMessages(clientSocket), "Server Thread").start();
                    Platform.runLater(() -> {
                        statusMsg.setText("Connected to server");
                        btnConnect.setText("Leave");
                        btnConnect.setStyle("-fx-background-color: red; -fx-text-fill: white;");
                        btnConnect.setOnAction(e -> {
                            disconnect();
                        });
                    });
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }, "Connection Thread").start();
    }

    @FXML
    public void sendMsg(ActionEvent actionEvent) {
        try {
            if (!clientSocket.isClosed() && !txtMessage.getText().isEmpty()) {
                dOS.writeUTF(txtMessage.getText());
                dOS.flush();
                displayMsg(txtUsername.getText() + ": "+ txtMessage.getText(), "client");
                txtMessage.setText("");
            }
        } catch (IOException e) {
            System.out.println("Error when sending a message : " +  e.getMessage());
        }
    }


    // Utility Methods
    private void disconnect() {
        try {
            Platform.runLater(() -> displayMsg("Disconnected from the server", "system"));
            dIS.close();
            dOS.close();
            clientSocket.close();
        } catch (IOException e) {
            System.out.println("Disconnected from the server");
            throw new RuntimeException(e);
        }
    }

    private void handleMessages(Socket clientSocket) {
        try {
            while (!clientSocket.isClosed()) {
                String msg = dIS.readUTF();
                displayMsg(msg, "server");
            }
        } catch (IOException e) {
            System.out.println("Client socket closed.");
        }
    }

    private void displayMsg(String inputMsg, String sender) {
        HBox bubble = new HBox();
        Label msg = new Label(inputMsg);
        msg.setWrapText(true);
        msg.setStyle("-fx-background-color: slateBlue; -fx-text-fill: white; -fx-padding: 8 12; -fx-background-radius: 15;");
        bubble.getChildren().add(msg);
        bubble.setAlignment(
                sender.equalsIgnoreCase("client") ? Pos.BASELINE_RIGHT :
                        sender.equalsIgnoreCase("server") ? Pos.BASELINE_LEFT : Pos.BASELINE_CENTER
        );
        Platform.runLater(() -> messagesVBox.getChildren().add(bubble));
    }
}
