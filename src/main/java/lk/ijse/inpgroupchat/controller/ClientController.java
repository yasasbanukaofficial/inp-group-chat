package lk.ijse.inpgroupchat.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.ResourceBundle;

public class ClientController implements Initializable {
    public Label statusMsg;
    public TextField txtUsername;
    public Button btnConnect;
    public ScrollPane scrollPane;
    public VBox messagesVBox;
    public Button btnAttach;
    public TextField txtMessage;
    public Button btnSend;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

    @FXML
    public void connectServer(ActionEvent actionEvent) {
    }

    @FXML
    public void sendMsg(ActionEvent actionEvent) {
    }
}
