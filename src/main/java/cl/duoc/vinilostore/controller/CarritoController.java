package cl.duoc.vinilostore.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.stage.Stage;

public class CarritoController {
    @FXML
    private void onClose(ActionEvent event){
        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow();

        stage.close();

    }
}

