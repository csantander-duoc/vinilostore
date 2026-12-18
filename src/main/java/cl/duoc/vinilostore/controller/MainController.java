package cl.duoc.vinilostore.controller;

import cl.duoc.vinilostore.dao.*;
import cl.duoc.vinilostore.model.*;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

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
    @FXML private Label lblFormulario;
    @FXML private Label lblInventario;
    @FXML private TableView<Producto> tblProductos;
    @FXML private TableColumn<Producto, String> colTipo;
    @FXML private TableColumn<Producto, String> colTitulo;
    @FXML private TableColumn<Producto, String> colArtista;
    @FXML private TableColumn<Producto, String> colGenero;
    @FXML private TableColumn<Producto, Integer> colPrecio;
    @FXML private TableColumn<Producto, Integer> colStock;
    @FXML private Button btnEliminar;
    @FXML private Button btnEditar;
    @FXML private Button btnAgregarCarrito;
    @FXML private Button btnVerCarrito;

    private List<Genero> generos = new ArrayList<>();
    private List<Velocidad> velocidades = new ArrayList<>();
    private List<Tamanio> tamanios = new ArrayList<>();
    private List<TipoProducto> tipoproductos = new ArrayList<>();
    private List<Producto> productos = new ArrayList<>();

    private boolean modo_edicion = false;

    @FXML
    private void initialize() {
        cmbTipo.valueProperty().addListener(
                (observable, valorAnterior, valorActual) -> {
                    actualizarCamposPorTipo();
                }
        );
        colTipo.setCellValueFactory(
                cell -> new SimpleStringProperty(cell.getValue().getTipoProducto().getNombre())
        );
        colTitulo.setCellValueFactory(
                cell -> new SimpleStringProperty(cell.getValue().getTitulo())
        );
        colArtista.setCellValueFactory(
                cell -> new SimpleStringProperty(cell.getValue().getArtista())
        );
        colGenero.setCellValueFactory(
                cell -> new SimpleStringProperty(cell.getValue().getGenero().getNombre())
        );
        colPrecio.setCellValueFactory(
                cell -> new SimpleIntegerProperty(cell.getValue().getPrecio()).asObject()
        );
        colStock.setCellValueFactory(
                cell -> new SimpleIntegerProperty(cell.getValue().getStock()).asObject()
        );
        tblProductos.getSelectionModel().setSelectionMode(
                SelectionMode.MULTIPLE
        );
        tblProductos.getSelectionModel()
                .getSelectedItems()
                .addListener((ListChangeListener<Producto>) change -> {
                    while (change.next()) {
                        List<Producto> seleccionados = tblProductos.getSelectionModel().getSelectedItems();
                        if (seleccionados.isEmpty()){
                            btnEditar.setDisable(true);
                            btnEliminar.setDisable(true);
                            btnAgregarCarrito.setDisable(true);
                        } else if (seleccionados.size()==1){
                            btnEditar.setDisable(false);
                            btnEliminar.setDisable(false);
                            btnAgregarCarrito.setDisable(false);
                        } else {
                            btnEditar.setDisable(true);
                            btnEliminar.setDisable(false);
                            btnAgregarCarrito.setDisable(false);
                        }
                    }
                });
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
        btnEliminar.setDisable(true);
        btnEditar.setDisable(true);
        btnAgregarCarrito.setDisable(true);
    }

    @FXML
    private void onLimpiar() {
        txtAnio.setText("");
        txtStock.setText("");
        txtArtista.setText("");
        txtPrecio.setText("");
        txtTitulo.setText("");
    }



    @FXML
    private void onGuardar() {
        if(!validarCampos()){
            return;
        }
        String titulo = txtTitulo.getText().trim();
        String artista = txtArtista.getText().trim();

        int precio = Integer.parseInt(txtPrecio.getText().trim());
        int stock = Integer.parseInt(txtStock.getText().trim());
        int anio = Integer.parseInt(txtAnio.getText().trim());
        TipoProducto tipo_producto = cmbTipo.getSelectionModel().getSelectedItem();
        Genero genero = cmbGenero.getSelectionModel().getSelectedItem();
        if (tipo_producto.getId() == 1){
            Velocidad velocidad = cmbVelocidad.getSelectionModel().getSelectedItem();
            Tamanio tamanio = cmbTamanio.getSelectionModel().getSelectedItem();
            Producto producto = new Vinilo(0, titulo, artista, precio, stock, anio, genero, velocidad, tamanio, tipo_producto);
            try{
                productoDAO.insertar(producto);
            }catch (PersistenciaException e){
                System.out.println("Error al insertar");
            }
        }else {
            Producto producto = new CD(0,titulo, artista, precio, stock, anio, genero,tipo_producto);
            try{
                productoDAO.insertar(producto);
            }catch (PersistenciaException e){
                System.out.println("Error al insertar");
            }
        }
        recargarTabla();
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

    @FXML
    private void onEditar(){
        if (!modo_edicion){
            modo_edicion = true;
            tblProductos.setDisable(true);
            lblFormulario.setText("Editar producto");
            lblInventario.setDisable(true);
            btnEliminar.setDisable(true);
            btnAgregarCarrito.setDisable(true);
            btnVerCarrito.setDisable(true);
            btnEditar.setText("Cancelar");
        } else {
            modo_edicion = false;
            tblProductos.setDisable(false);
            lblFormulario.setText("Agregar producto");
            lblInventario.setDisable(false);
            btnEliminar.setDisable(false);
            btnAgregarCarrito.setDisable(false);
            btnVerCarrito.setDisable(false);
            btnEditar.setText("Editar");
        }


    }

    @FXML
    private void onEliminar(){

    }

    private void cargarEntidades(){
        try {
            generos = generoDAO.obtenerTodos();
            velocidades = velocidadDAO.obtenerTodos();
            tamanios = tamanioDAO.obtenerTodos();
            tipoproductos = tipoProductoDAO.obtenerTodos();

            cmbGenero.getItems().addAll(generos);
            cmbTipo.getItems().addAll(tipoproductos);
            cmbTamanio.getItems().addAll(tamanios);
            cmbVelocidad.getItems().addAll(velocidades);

            recargarTabla();

        } catch (PersistenciaException e) {
            //tabla.getItems().clear();
            //mostrarError("Error al leer la información con los DAO: " + e.getMessage());
        }
    }

    private void recargarTabla(){
        try{
            productos = productoDAO.obtenerTodos();
            tblProductos.setItems(FXCollections.observableArrayList(productos));
        } catch (PersistenciaException e) {
            System.out.println(e);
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

    private boolean validarCampos() {
        if (txtTitulo.getText().trim().isEmpty()) {
            return false;
        }
        if (txtArtista.getText().trim().isEmpty()) {
            return false;
        }
        if (cmbTipo.getValue() == null) {
            return false;
        }
        if (cmbGenero.getValue() == null) {
            return false;
        }
        try {
            int precio = Integer.parseInt(txtPrecio.getText().trim());
            if (precio <= 0) {
                return false;
            }
        } catch (NumberFormatException e) {
            return false;
        }
        try {
            int stock = Integer.parseInt(txtStock.getText().trim());
            if (stock < 0) {
                return false;
            }
        } catch (NumberFormatException e) {
            return false;
        }
        try {
            int anio = Integer.parseInt(txtAnio.getText().trim());
            if (anio < 1900 || anio > 2026) {
                return false;
            }
        } catch (NumberFormatException e) {
            return false;
        }
        if (cmbTipo.getValue().getId()==1){
            if (cmbVelocidad.getValue() == null) {
                return false;
            }
            if (cmbTamanio.getValue()== null){
                return false;
            }
        }

        return true;
    }

}
