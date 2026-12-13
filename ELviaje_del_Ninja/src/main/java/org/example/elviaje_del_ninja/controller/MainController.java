package org.example.elviaje_del_ninja.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.elviaje_del_ninja.app.HelloController;
import org.example.elviaje_del_ninja.model.Mision;
import org.example.elviaje_del_ninja.service.MisionService;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class MainController {

    @FXML
    private TableView<Mision> tablaMisiones;

    @FXML
    private TableColumn<Mision, String> colTitulo;

    @FXML
    private TableColumn<Mision, String> colTipo;

    @FXML
    private TableColumn<Mision, String> colDetalle;

    @FXML
    private TableColumn<Mision, String> colEstado;

    @FXML
    private TableColumn<Mision, String> colNinja;

    @FXML
    private TableColumn<Mision, String> colRecompensaBase;

    @FXML
    private TableColumn<Mision, String> colRecompensaNeta;

    @FXML
    private Label lblEstado;

    private final MisionService misionService = new MisionService();
    private final ObservableList<Mision> listaMisiones = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        configurarColumnas();
        tablaMisiones.setItems(listaMisiones);
        cargarMisiones();
    }

    private void configurarColumnas() {
        colTitulo.setCellValueFactory(dato ->
                new SimpleStringProperty(dato.getValue().getTitulo()));

        colTipo.setCellValueFactory(dato ->
                new SimpleStringProperty(dato.getValue().getTipo()));

        colDetalle.setCellValueFactory(dato ->
                new SimpleStringProperty(dato.getValue().getDetalleEspecifico()));

        colEstado.setCellValueFactory(dato ->
                new SimpleStringProperty(dato.getValue().getEstado()));

        colNinja.setCellValueFactory(dato -> {
            Mision mision = dato.getValue();
            String nombreNinja = (mision.getNinjaAsignado() != null)
                    ? mision.getNinjaAsignado().getNombre()
                    : "Sin asignar";
            return new SimpleStringProperty(nombreNinja);
        });

        colRecompensaBase.setCellValueFactory(dato ->
                new SimpleStringProperty(String.format("$%,.0f", dato.getValue().getRecompensaBase())));

        colRecompensaNeta.setCellValueFactory(dato ->
                new SimpleStringProperty(String.format("$%,.0f", dato.getValue().calcularRecompensaNeta())));
    }

    private void cargarMisiones() {
        try {
            List<Mision> misiones = misionService.listarTodas();
            listaMisiones.setAll(misiones);
            lblEstado.setText("Misiones registradas: " + misiones.size());
        } catch (SQLException e) {
            lblEstado.setText("Error de conexión con MySQL.");
            mostrarAlerta(Alert.AlertType.ERROR, "Error de BD", "No se pudieron cargar las misiones: " + e.getMessage());
        }
    }

    @FXML
    private void onNuevaMision() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/org/example/elviaje_del_ninja/form-view.fxml")
            );
            Parent root = loader.load();
            HelloController formController = loader.getController();

            Stage modalStage = new Stage();
            modalStage.setTitle("Nueva Misión");
            modalStage.initModality(Modality.APPLICATION_MODAL);
            modalStage.initOwner(tablaMisiones.getScene().getWindow());
            modalStage.setResizable(false);
            modalStage.setScene(new Scene(root));
            modalStage.showAndWait();

            if (formController.isGuardado()) {
                cargarMisiones();
                lblEstado.setText("Misión guardada. Total: " + listaMisiones.size());
            }
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo abrir el formulario: " + e.getMessage());
        }
    }

    @FXML
    private void onAvanzarEstado() {
        Mision seleccionada = tablaMisiones.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Aviso", "Selecciona una misión primero.");
            return;
        }

        try {
            misionService.avanzarEstado(seleccionada);
            tablaMisiones.refresh();
            lblEstado.setText("Estado actualizado a: " + seleccionada.getEstado());
        } catch (IllegalStateException | IllegalArgumentException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Aviso", e.getMessage());
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de BD", "No se pudo actualizar el estado: " + e.getMessage());
        }
    }

    @FXML
    private void onEliminarMision() {
        Mision seleccionada = tablaMisiones.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Aviso", "Selecciona una misión primero.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Eliminar la misión '" + seleccionada.getTitulo() + "'?");

        Optional<ButtonType> resultado = confirmacion.showAndWait();
        if (resultado.isEmpty() || resultado.get() != ButtonType.OK) {
            return;
        }

        try {
            misionService.eliminarMision(seleccionada);
            cargarMisiones();
            lblEstado.setText("Misión eliminada.");
        } catch (IllegalStateException | IllegalArgumentException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Aviso", e.getMessage());
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de BD", "No se pudo eliminar la misión: " + e.getMessage());
        }
    }

    @FXML
    private void onActualizar() {
        cargarMisiones();
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
