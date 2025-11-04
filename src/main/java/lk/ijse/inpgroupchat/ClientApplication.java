package lk.ijse.inpgroupchat;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Objects;

public class ClientApplication extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(Objects.requireNonNull(ClientApplication.class.getResource("/view/Client.fxml")));
        stage.setScene(new Scene(root));
        stage.setTitle("Group Chat");
        stage.show();

        Parent client2 = FXMLLoader.load(Objects.requireNonNull(ClientApplication.class.getResource("/view/Client.fxml")));
        Stage stage2 = new Stage();
        stage2.setHeight(stage.getHeight());
        stage2.setWidth(stage.getWidth());
        stage2.setTitle("Group Chat");
        stage2.setScene(new Scene(client2));
        stage2.show();
    }
}
