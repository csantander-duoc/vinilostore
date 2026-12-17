package cl.duoc.vinilostore.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Locale;


public class MainController {
    private static final Locale LOCALE_CL = Locale.forLanguageTag("es-CL");

    @FXML private ComboBox<String> cmbTipo;
    @FXML private ComboBox<String> cmbGenero;
    @FXML private ComboBox<String> cmbVelocidad;
    @FXML private ComboBox<String> cmbTamano;
    @FXML private TextField txtTitulo;
    @FXML private TextField txtArtista;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtStock;
    @FXML private TextField txtAnio;
    @FXML private Button btnGuardar;
    @FXML private Button btnLimpiar;
    @FXML private TableView<String> tblProductos;


    private void initialize() {

    }
    @FXML
    private void onLimpiar() {

    }
    @FXML
    private void onGuardar() {

    }
    @FXML
    private void onOpenCarrito() throws IOException{
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/cl/duoc/vinilostore/view/carrito_modal.fxml")
        );

        Parent root = loader.load();

        Stage stage = new Stage();

        stage.setTitle("Mi carrito");
        stage.setScene(new Scene(root));

        // Configuración modal
        stage.initModality(Modality.APPLICATION_MODAL);

        // Evita que se redimensione
        stage.setResizable(false);

        // Mostrar ventana
        stage.showAndWait();

    }

}
