package org.example.elviaje_del_ninja.app;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.elviaje_del_ninja.model.Mision;
import org.example.elviaje_del_ninja.model.MisionAldea;
import org.example.elviaje_del_ninja.model.MisionIsla;
import org.example.elviaje_del_ninja.model.Ninja;
import org.example.elviaje_del_ninja.service.MisionService;
import org.example.elviaje_del_ninja.service.NinjaService;

import java.sql.SQLException;
import java.util.List;

public class HelloController {

    private static final String TIPO_ALDEA = "Aldea";
    private static final String TIPO_ISLA = "Isla";

    @FXML
    private TextField txtTitulo;

    @FXML
    private ComboBox<String> cmbTipo;

    @FXML
    private TextField txtRecompensaBase;

    @FXML
    private ComboBox<Ninja> cmbNinja;

    @FXML
    private VBox boxAldea;

    @FXML
    private TextField txtAldeaDestino;

    @FXML
    private VBox boxIsla;

    @FXML
    private TextField txtDistanciaKm;

    @FXML
    private Label lblReglaCalculo;

    @FXML
    private Label lblVistaPrevia;

    private final NinjaService ninjaService = new NinjaService();
    private final MisionService misionService = new MisionService();

    private boolean guardado = false;

    @FXML
    public void initialize() {
        cmbTipo.setItems(FXCollections.observableArrayList(TIPO_ALDEA, TIPO_ISLA));
        cmbTipo.getSelectionModel().selectFirst();

        cmbTipo.valueProperty().addListener((obs, anterior, nuevo) -> {
            actualizarCamposPorTipo(nuevo);
            actualizarVistaPrevia();
        });

        txtRecompensaBase.textProperty().addListener((obs, anterior, nuevo) -> actualizarVistaPrevia());
        txtDistanciaKm.textProperty().addListener((obs, anterior, nuevo) -> actualizarVistaPrevia());

        actualizarCamposPorTipo(TIPO_ALDEA);
        cargarNinjas();
        actualizarVistaPrevia();
    }

    private void cargarNinjas() {
        try {
            List<Ninja> ninjas = ninjaService.listarTodos();
            cmbNinja.setItems(FXCollections.observableArrayList(ninjas));
            if (!ninjas.isEmpty()) {
                cmbNinja.getSelectionModel().selectFirst();
            }
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de BD", "No se pudieron cargar los ninjas: " + e.getMessage());
        }
    }

    private void actualizarCamposPorTipo(String tipo) {
        boolean esAldea = TIPO_ALDEA.equals(tipo);

        boxAldea.setVisible(esAldea);
        boxAldea.setManaged(esAldea);

        boxIsla.setVisible(!esAldea);
        boxIsla.setManaged(!esAldea);

        if (esAldea) {
            lblReglaCalculo.setText("Descuento del 10% sobre recompensa base.");
        } else {
            lblReglaCalculo.setText("Bono de $500 por km.");
        }
    }

    private void actualizarVistaPrevia() {
        try {
            String textoBase = txtRecompensaBase.getText();
            if (textoBase == null || textoBase.isBlank()) {
                lblVistaPrevia.setText("Recompensa neta: $0");
                return;
            }

            double base = Double.parseDouble(textoBase.trim().replace(",", "."));
            if (base <= 0) {
                lblVistaPrevia.setText("Recompensa neta: monto debe ser mayor a 0");
                return;
            }

            if (TIPO_ALDEA.equals(cmbTipo.getValue())) {
                double neta = base * 0.90;
                lblVistaPrevia.setText(String.format("Recompensa neta: $%,.0f", neta));
            } else {
                String textoKm = txtDistanciaKm.getText();
                double km = (textoKm == null || textoKm.isBlank())
                        ? 0
                        : Double.parseDouble(textoKm.trim().replace(",", "."));
                double neta = base + (Math.max(km, 0) * 500.0);
                lblVistaPrevia.setText(String.format("Recompensa neta: $%,.0f", neta));
            }
        } catch (NumberFormatException e) {
            lblVistaPrevia.setText("Recompensa neta: valor inválido");
        }
    }

    @FXML
    private void onGuardar() {
        try {
            String titulo = txtTitulo.getText();
            String tipo = cmbTipo.getValue();
            Ninja ninjaSeleccionado = cmbNinja.getValue();

            if (txtRecompensaBase.getText() == null || txtRecompensaBase.getText().isBlank()) {
                throw new IllegalArgumentException("Ingresa la recompensa base.");
            }

            double recompensaBase;
            try {
                recompensaBase = Double.parseDouble(txtRecompensaBase.getText().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("La recompensa base debe ser un número válido.");
            }

            Mision nuevaMision;
            if (TIPO_ALDEA.equals(tipo)) {
                String aldeaDestino = txtAldeaDestino.getText();
                nuevaMision = new MisionAldea(titulo, recompensaBase, ninjaSeleccionado, aldeaDestino);
            } else if (TIPO_ISLA.equals(tipo)) {
                if (txtDistanciaKm.getText() == null || txtDistanciaKm.getText().isBlank()) {
                    throw new IllegalArgumentException("Ingresa la distancia en km.");
                }
                double distanciaKm;
                try {
                    distanciaKm = Double.parseDouble(txtDistanciaKm.getText().trim().replace(",", "."));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("La distancia debe ser un número válido.");
                }
                nuevaMision = new MisionIsla(titulo, recompensaBase, ninjaSeleccionado, distanciaKm);
            } else {
                throw new IllegalArgumentException("Selecciona un tipo de misión.");
            }

            misionService.registrarMision(nuevaMision);
            guardado = true;
            cerrarVentana();
        } catch (IllegalArgumentException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Datos inválidos", e.getMessage());
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de BD", "No se pudo guardar la misión: " + e.getMessage());
        }
    }

    @FXML
    private void onCancelar() {
        guardado = false;
        cerrarVentana();
    }

    public boolean isGuardado() {
        return guardado;
    }

    private void cerrarVentana() {
        Stage stage = (Stage) txtTitulo.getScene().getWindow();
        stage.close();
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
