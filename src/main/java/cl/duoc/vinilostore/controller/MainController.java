package cl.duoc.vinilostore.controller;

import cl.duoc.vinilostore.dao.*;
import cl.duoc.vinilostore.model.*;
import javafx.application.Platform;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
import javafx.stage.Modality;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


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
    @FXML private Label lblPrompter;
    @FXML private HBox pnlPrompter;

    private List<Genero> generos = new ArrayList<>();
    private List<Velocidad> velocidades = new ArrayList<>();
    private List<Tamanio> tamanios = new ArrayList<>();
    private List<TipoProducto> tipoproductos = new ArrayList<>();
    private List<Producto> productos = new ArrayList<>();

    private boolean modo_edicion = false;
    private Producto selectedProduct = null;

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

        tblProductos.getSelectionModel()
                .getSelectedItems()
                .addListener((ListChangeListener<Producto>) change -> {
                    while (change.next()) {
                        List<Producto> seleccionados = tblProductos.getSelectionModel().getSelectedItems();
                        if (seleccionados.isEmpty()){
                            btnEditar.setDisable(true);
                            btnEliminar.setDisable(true);
                        } else {
                            btnEditar.setDisable(false);
                            btnEliminar.setDisable(false);
                        }
                    }
                });
        tblProductos.setColumnResizePolicy(
                TableView.UNCONSTRAINED_RESIZE_POLICY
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
        btnEliminar.setDisable(true);
        btnEditar.setDisable(true);
    }

    @FXML
    private void onLimpiar() {
        limpiarCampos();
        lblPrompter.setText("Formulario limpiado.");
        pnlPrompter.setStyle("-fx-background-color: #345A80;");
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
            if (!modo_edicion){
                Producto producto = new Vinilo(0, titulo, artista, precio, stock, anio, genero, velocidad, tamanio, tipo_producto);
                try{
                    productoDAO.insertar(producto);
                    lblPrompter.setText("Vinilo insertado con éxito.");
                    pnlPrompter.setStyle("-fx-background-color: #345A80;");
                }catch (PersistenciaException e){
                    lblPrompter.setText("Error al insertar vinilo. "+e.getMessage());
                    pnlPrompter.setStyle("-fx-background-color:  #db1300;");
                }
            } else {
                Producto producto = new Vinilo(selectedProduct.getId(), titulo, artista, precio, stock, anio, genero, velocidad, tamanio, tipo_producto);
                try{
                    productoDAO.actualizar(producto);
                    lblPrompter.setText("Vinilo actualizado con éxito.");
                    pnlPrompter.setStyle("-fx-background-color: #345A80;");
                }catch (PersistenciaException e){
                    lblPrompter.setText("Error al actualizar vinilo. "+e.getMessage());
                    pnlPrompter.setStyle("-fx-background-color:  #db1300;");
                }
                salirModoEdicion();
            }
        }else {
            if (!modo_edicion){
                Producto producto = new CD(0,titulo, artista, precio, stock, anio, genero,tipo_producto);
                try{
                    productoDAO.insertar(producto);
                    lblPrompter.setText("CD insertado con éxito.");
                    pnlPrompter.setStyle("-fx-background-color: #345A80;");
                }catch (PersistenciaException e){
                    lblPrompter.setText("Error al insertar CD. "+e.getMessage());
                    pnlPrompter.setStyle("-fx-background-color:  #db1300;");
                }
            } else {
                Producto producto = new CD(selectedProduct.getId(),titulo, artista, precio, stock, anio, genero,tipo_producto);
                try{
                    productoDAO.actualizar(producto);
                    lblPrompter.setText("CD actualizado con éxito.");
                    pnlPrompter.setStyle("-fx-background-color: #345A80;");
                }catch (PersistenciaException e){
                    lblPrompter.setText("Error al actualizar CD. "+e.getMessage());
                    pnlPrompter.setStyle("-fx-background-color:  #db1300;");
                }
                salirModoEdicion();
            }

        }

        recargarTabla();
        ajustarColumnas();
        limpiarCampos();
    }

    @FXML
    private void onEditar(){
        if (!modo_edicion){
            modo_edicion = true;
            tblProductos.setDisable(true);
            lblFormulario.setText("Editar producto");
            lblInventario.setDisable(true);
            btnEliminar.setDisable(true);
            btnEditar.setText("Cancelar");
            selectedProduct = tblProductos.getSelectionModel().getSelectedItem();
            txtTitulo.setText(selectedProduct.getTitulo());
            txtArtista.setText(selectedProduct.getArtista());
            txtPrecio.setText(String.valueOf(selectedProduct.getPrecio()));
            txtStock.setText(String.valueOf(selectedProduct.getStock()));
            txtAnio.setText(String.valueOf(selectedProduct.getAnio()));
            cmbTipo.getItems().stream()
                    .filter(tipo -> tipo.getId() == selectedProduct.getTipoProducto().getId())
                    .findFirst()
                    .ifPresent(tipo -> cmbTipo.getSelectionModel().select(tipo));
            cmbGenero.getItems().stream()
                    .filter(genero -> genero.getId() == selectedProduct.getGenero().getId())
                    .findFirst()
                    .ifPresent(genero -> cmbGenero.getSelectionModel().select(genero));

            if (selectedProduct.getTipoProducto().getId() == 1){
                Vinilo selectedVinilo = (Vinilo) selectedProduct;
                cmbVelocidad.getItems().stream()
                        .filter(velocidad -> velocidad.getId() == selectedVinilo.getVelocidad().getId())
                        .findFirst()
                        .ifPresent(velocidad -> cmbVelocidad.getSelectionModel().select(velocidad));
                cmbTamanio.getItems().stream()
                        .filter(tamanio -> tamanio.getId() == selectedVinilo.getTamanio().getId())
                        .findFirst()
                        .ifPresent(tamanio -> cmbTamanio.getSelectionModel().select(tamanio));
                cmbVelocidad.setDisable(false);
                cmbTamanio.setDisable(false);
            } else {
                cmbVelocidad.setDisable(true);
                cmbTamanio.setDisable(true);
            }

        } else {
            salirModoEdicion();
        }
    }

    @FXML
    private void onEliminar(){
        Producto producto = tblProductos.getSelectionModel().getSelectedItem();
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

        alert.setTitle("Confirmar eliminación");
        alert.setHeaderText("¿Estás seguro de eliminar el producto '"+producto.getTitulo()+"'?");
        alert.setContentText("Esta acción no se puede deshacer.");
        alert.initModality(Modality.WINDOW_MODAL);
        Optional<ButtonType> resultado = alert.showAndWait();

        if (resultado.isPresent() &&
                resultado.get() == ButtonType.OK) {
            try{
                productoDAO.eliminar(producto.getId());
                lblPrompter.setText("Producto eliminado con éxito. ");
                pnlPrompter.setStyle("-fx-background-color:  #345A80;");
            } catch (PersistenciaException e) {
                lblPrompter.setText("Error al eliminar producto. "+e.getMessage());
                pnlPrompter.setStyle("-fx-background-color:  #db1300;");
            }
        }
        recargarTabla();
        ajustarColumnas();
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
            lblPrompter.setText("Datos cargados con éxito.");
            pnlPrompter.setStyle("-fx-background-color: #345A80;");

        } catch (PersistenciaException e) {
            lblPrompter.setText("Error al cargar datos: "+e.getMessage());
            pnlPrompter.setStyle("-fx-background-color:  #db1300;");
        }
    }

    private void recargarTabla(){
        try{
            productos = productoDAO.obtenerTodos();
            tblProductos.setItems(FXCollections.observableArrayList(productos));
            Platform.runLater(() -> {
                ajustarColumnas();
            });
        } catch (PersistenciaException e) {
            lblPrompter.setText("Error al cargar datos de productos: "+e.getMessage());
            pnlPrompter.setStyle("-fx-background-color:  #db1300;");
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
            lblPrompter.setText("Campo 'Título' vacío.");
            pnlPrompter.setStyle("-fx-background-color:  #db1300;");
            return false;
        }
        if (txtArtista.getText().trim().isEmpty()) {
            lblPrompter.setText("Campo 'Artista' vacío.");
            pnlPrompter.setStyle("-fx-background-color:  #db1300;");
            return false;
        }
        if (txtPrecio.getText().trim().isEmpty()) {
            lblPrompter.setText("Campo 'Precio' vacío.");
            pnlPrompter.setStyle("-fx-background-color:  #db1300;");
            return false;
        } else {
            try {
                int precio = Integer.parseInt(txtPrecio.getText().trim());
                if (precio <= 0) {
                    lblPrompter.setText("Campo 'Precio' no puede ser menor que 0.");
                    pnlPrompter.setStyle("-fx-background-color:  #db1300;");
                    return false;
                }
            } catch (NumberFormatException e) {
                lblPrompter.setText("Campo 'Precio' debe ser un numero válido.");
                pnlPrompter.setStyle("-fx-background-color:  #db1300;");
                return false;
            }
        }

        if (txtStock.getText().trim().isEmpty()) {
            lblPrompter.setText("Campo 'Stock' vacío.");
            pnlPrompter.setStyle("-fx-background-color:  #db1300;");
            return false;
        } else {
            try {
                int stock = Integer.parseInt(txtStock.getText().trim());
                if (stock < 0) {
                    lblPrompter.setText("Campo 'Stock' no puede ser menor que 0.");
                    pnlPrompter.setStyle("-fx-background-color:  #db1300;");
                    return false;
                }
            } catch (NumberFormatException e) {
                lblPrompter.setText("Campo 'Stock' debe ser un numero válido.");
                pnlPrompter.setStyle("-fx-background-color:  #db1300;");
                return false;
            }
        }

        if (txtAnio.getText().trim().isEmpty()) {
            lblPrompter.setText("Campo 'Año' vacío.");
            pnlPrompter.setStyle("-fx-background-color:  #db1300;");
            return false;
        } else {
            try {
                int anio = Integer.parseInt(txtAnio.getText().trim());
                if (anio < 1900 || anio > LocalDate.now().getYear()) {
                    lblPrompter.setText("Campo 'Año' debe estar entre 1900 y el actual.");
                    pnlPrompter.setStyle("-fx-background-color:  #db1300;");
                    return false;
                }
            } catch (NumberFormatException e) {
                lblPrompter.setText("Campo 'Año' debe ser un numero válido.");
                pnlPrompter.setStyle("-fx-background-color:  #db1300;");
                return false;
            }
        }


        return true;
    }

    private void limpiarCampos(){
        txtAnio.setText("");
        txtStock.setText("");
        txtArtista.setText("");
        txtPrecio.setText("");
        txtTitulo.setText("");
    }

    private void salirModoEdicion(){
        modo_edicion = false;
        tblProductos.setDisable(false);
        lblFormulario.setText("Agregar producto");
        lblInventario.setDisable(false);
        btnEliminar.setDisable(false);
        btnEditar.setText("Editar");
        selectedProduct = null;
        limpiarCampos();
    }

    private void ajustarColumnas() {
        for (TableColumn<Producto, ?> columna : tblProductos.getColumns()) {
            Text texto = new Text(columna.getText());
            double ancho = texto.getLayoutBounds().getWidth() + 30;

            for (int i = 0; i < tblProductos.getItems().size(); i++) {
                Object valor = columna.getCellData(i);
                if (valor != null) {
                    texto = new Text(valor.toString());
                    ancho = Math.max(
                            ancho,
                            texto.getLayoutBounds().getWidth() + 30
                    );
                }
            }
            columna.setPrefWidth(ancho);
        }
    }

}
