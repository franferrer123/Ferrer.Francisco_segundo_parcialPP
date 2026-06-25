/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import exception.ProductoDuplicadoException;
import models.*;
import util.ServicioJSON;
import util.ServicioProductosJSON;
import java.util.List;
/**
 *
 * @author franf
 */

public class ControladorTienda {
    @FXML private TextField txtCodigo;
    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtStock;
    @FXML private TextField txtEspecifico;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private ComboBox<Proveedor> cmbProveedor;

    @FXML private TableView<Producto> tablaProductos;
    @FXML private TableColumn<Producto, String> colCodigo;
    @FXML private TableColumn<Producto, String> colMarca;
    @FXML private TableColumn<Producto, String> colModelo;
    @FXML private TableColumn<Producto, Double> colPrecio;
    @FXML private TableColumn<Producto, Integer> colStock;
    @FXML private TableColumn<Producto, String> colProveedor;

    private final ObservableList<Producto> listaProductos = FXCollections.observableArrayList();
    private final ObservableList<Proveedor> listaProveedores = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        List<Proveedor> proveedoresCargados = ServicioJSON.cargarProveedores();
        listaProveedores.addAll(proveedoresCargados);
        cmbProveedor.setItems(listaProveedores);
        if (!listaProveedores.isEmpty()) {
            cmbProveedor.getSelectionModel().selectFirst();
        }
        cmbTipo.setItems(FXCollections.observableArrayList("Electronico", "Alimenticio"));
        cmbTipo.getSelectionModel().selectFirst();
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        colProveedor.setCellValueFactory(new PropertyValueFactory<>("nombreProveedor"));
        listaProductos.addAll(ServicioProductosJSON.cargarProductos(listaProveedores));
        tablaProductos.setItems(listaProductos);
        tablaProductos.getSelectionModel().selectedItemProperty().addListener((observador, anterior, nuevo) -> {
            if (nuevo != null) {
                txtCodigo.setText(nuevo.getCodigo());
                txtCodigo.setDisable(true);
                txtMarca.setText(nuevo.getMarca());
                txtModelo.setText(nuevo.getModelo());
                txtPrecio.setText(String.valueOf(nuevo.getPrecio()));
                txtStock.setText(String.valueOf(nuevo.getStock()));
                cmbProveedor.setValue(nuevo.getProveedorAsociado());
                if (nuevo instanceof Electronico) {
                    cmbTipo.setValue("Electronico");
                    txtEspecifico.setText(String.valueOf(((Electronico) nuevo).getGarantiaMeses()));
                } else if (nuevo instanceof Alimenticio) {
                    cmbTipo.setValue("Alimenticio");
                    txtEspecifico.setText(((Alimenticio) nuevo).getFechaVencimiento());
                }
            }
        });
    }
    @FXML
    private void alRegistrar() {
        try {
            String codigo = txtCodigo.getText().trim();
            String marca = txtMarca.getText().trim();
            String modelo = txtModelo.getText().trim();
            double precio = Double.parseDouble(txtPrecio.getText().trim());
            int stock = Integer.parseInt(txtStock.getText().trim());
            String tipo = cmbTipo.getValue();
            Proveedor prov = cmbProveedor.getValue();

            if (prov == null) {
                mostrarMensajeAlerta("Validacion", "Debe seleccionar un proveedor existente.", Alert.AlertType.WARNING);
                return;
            }
            for (Producto p : listaProductos) {
                if (p.getCodigo().equalsIgnoreCase(codigo)) {
                    throw new ProductoDuplicadoException("El codigo de producto '" + codigo + "' ya se encuentra registrado.");
                }
            }
            Producto nuevoProducto = null;
            if (tipo.equals("Electronico")) {
                int garantia = Integer.parseInt(txtEspecifico.getText().trim());
                nuevoProducto = new Electronico(codigo, marca, modelo, precio, stock, prov, garantia);
            } else if (tipo.equals("Alimenticio")) {
                String vencimiento = txtEspecifico.getText().trim();
                nuevoProducto = new Alimenticio(codigo, marca, modelo, precio, stock, prov, vencimiento);
            }

            if (nuevoProducto != null) {
                listaProductos.add(nuevoProducto);
                ServicioProductosJSON.guardarProductos(listaProductos);
                limpiarCamposFormulario();
            }
        } catch (ProductoDuplicadoException e) {
            mostrarMensajeAlerta("Validacion de Codigo", e.getMessage(), Alert.AlertType.WARNING);
        } catch (NumberFormatException e) {
            mostrarMensajeAlerta("Error de Formato", "Asegurate de ingresar numeros validos en Precio, Stock o Garantia.", Alert.AlertType.ERROR);
        }
    }
    @FXML
    private void alModificar() {
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensajeAlerta("Seleccion", "Por favor, selecciona un producto de la tabla para modificar.", Alert.AlertType.INFORMATION);
            return;
        }
        try {
            seleccionado.setMarca(txtMarca.getText().trim());
            seleccionado.setModelo(txtModelo.getText().trim());
            seleccionado.setPrecio(Double.parseDouble(txtPrecio.getText().trim()));
            seleccionado.setStock(Integer.parseInt(txtStock.getText().trim()));
            seleccionado.setProveedorAsociado(cmbProveedor.getValue());

            if (seleccionado instanceof Electronico) {
                ((Electronico) seleccionado).setGarantiaMeses(Integer.parseInt(txtEspecifico.getText().trim()));
            } else if (seleccionado instanceof Alimenticio) {
                ((Alimenticio) seleccionado).setFechaVencimiento(txtEspecifico.getText().trim());
            }

            tablaProductos.refresh();
            ServicioProductosJSON.guardarProductos(listaProductos);
            limpiarCamposFormulario();
        } catch (NumberFormatException e) {
            mostrarMensajeAlerta("Error de Formato", "Verifica que los valores numericos editados sean correctos.", Alert.AlertType.ERROR);
        }
    }
    @FXML
    private void alEliminar() {
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensajeAlerta("Seleccion", "Por favor, selecciona un producto de la tabla para eliminar.", Alert.AlertType.INFORMATION);
            return;
        }
        listaProductos.remove(seleccionado);
        ServicioProductosJSON.guardarProductos(listaProductos);
        limpiarCamposFormulario();
    }
    private void limpiarCamposFormulario() {
        txtCodigo.clear();
        txtCodigo.setDisable(false);
        txtMarca.clear();
        txtModelo.clear();
        txtPrecio.clear();
        txtStock.clear();
        txtEspecifico.clear();
        tablaProductos.getSelectionModel().clearSelection();
    }
    private void mostrarMensajeAlerta(String titulo, String contenido, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(contenido);
        alerta.showAndWait();
    }
}
   
