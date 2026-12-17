package cl.duoc.vinilostore.controller;

import cl.duoc.vinilostore.dao.*;
import cl.duoc.vinilostore.model.*;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;


public class MainController {
    private final GeneroDAO generoDAO = new MySqlGeneroDAO();
    private final VelocidadDAO velocidadDAO = new MySqlVelocidadDAO();
    private final TamanioDAO tamanioDAO = new MySqlTamanioDAO();
    private final TipoProductoDAO tipoProductoDAO = new MySqlTipoProductoDAO();
    private final ProductoDAO productoDAO = new MySqlProductoDAO();

    private static final Locale LOCALE_CL = Locale.forLanguageTag("es-CL");

    @FXML private ComboBox<TipoProducto> cmbTipo;
    @FXML private ComboBox<Genero> cmbGenero;
    @FXML private ComboBox<Velocidad> cmbVelocidad;
    @FXML private ComboBox<Tamanio> cmbTamanio;
    @FXML private TextField txtTitulo;
    @FXML private TextField txtArtista;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtStock;
    @FXML private TextField txtAnio;
    @FXML private Label lblTamanio;
    @FXML private Label lblVelocidad;
    @FXML private TableView<String> tblProductos;



    private List<Genero> generos = new ArrayList<>();
    private List<Velocidad> velocidades = new ArrayList<>();
    private List<Tamanio> tamanios = new ArrayList<>();
    private List<TipoProducto> tipoproductos = new ArrayList<>();
    private List<Producto> productos = new ArrayList<>();

    @FXML
    private void initialize() {
        cmbTipo.valueProperty().addListener(
                (observable, valorAnterior, valorActual) -> {
                    actualizarCamposPorTipo();
                }
        );
        cargarEntidades();
        cmbTipo.getSelectionModel().selectFirst();
        cmbGenero.getSelectionModel().selectFirst();
        cmbVelocidad.getSelectionModel().selectFirst();
        cmbTamanio.getSelectionModel().selectFirst();
        txtTitulo.setText("");
        txtArtista.setText("");
        txtPrecio.setText("");
        txtStock.setText("");
        txtAnio.setText("");

        //cmbTipo.valueProperty().addListener((obs, anterior, actual) -> actualizarCamposPorTipo());

        /*colId.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getId()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
        colDescripcion.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDescripcion()));
        colSesiones.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getSesiones()));
        colDuracion.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getDuracion()));
        colCosto.setCellValueFactory(c ->
                new SimpleStringProperty(formatearCosto(c.getValue().calcularCostoTratamiento())));
        tabla.setPlaceholder(new Label("No hay tratamientos para mostrar."));*/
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
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setResizable(false);
        stage.showAndWait();
    }

    private void cargarEntidades(){

        try {
            generos = generoDAO.obtenerTodos();
            velocidades = velocidadDAO.obtenerTodos();
            tamanios = tamanioDAO.obtenerTodos();
            tipoproductos = tipoProductoDAO.obtenerTodos();
            productos = productoDAO.obtenerTodos();

            cmbGenero.getItems().addAll(generos);
            cmbTipo.getItems().addAll(tipoproductos);
            cmbTamanio.getItems().addAll(tamanios);
            cmbVelocidad.getItems().addAll(velocidades);

            //tabla.setItems(FXCollections.observableArrayList(dao.obtenerTodos()));
        } catch (PersistenciaException e) {
            //tabla.getItems().clear();
            //mostrarError("Error al leer la información con los DAO: " + e.getMessage());
        }
    }

    private void actualizarCamposPorTipo() {

        TipoProducto tipoSeleccionado = cmbTipo.getValue();

        boolean esVinilo = tipoSeleccionado.getId() == 2;

        cmbVelocidad.setDisable(esVinilo);
        lblVelocidad.setDisable(esVinilo);
        cmbTamanio.setDisable(esVinilo);
        lblTamanio.setDisable(esVinilo);
    }


}
