package cl.duoc.vinilostore.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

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
}
