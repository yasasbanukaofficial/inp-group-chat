module lk.ijse.inpgroupchat {
    requires javafx.controls;
    requires javafx.fxml;


    opens lk.ijse.inpgroupchat.controller to javafx.fxml;
    exports lk.ijse.inpgroupchat;
}