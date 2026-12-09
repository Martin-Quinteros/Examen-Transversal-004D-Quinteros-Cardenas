package org.example.rocvivaexamen.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.rocvivaexamen.excepcion.PersistenciaException;
import org.example.rocvivaexamen.excepcion.ReglaNegocioException;
import org.example.rocvivaexamen.modelo.Clase;
import org.example.rocvivaexamen.modelo.Instructor;
import org.example.rocvivaexamen.repositorio.ClaseRepository;

import java.io.IOException;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class PrincipalController {
    private static final NumberFormat FORMATO_MONEDA = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL"));
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    @FXML
    private TextField txtBuscar;
    @FXML private TableView<Clase> tablaClases;
    @FXML private TableColumn<Clase, String> colCodigo;
    @FXML private TableColumn<Clase, String> colNombre;
    @FXML private TableColumn<Clase, String> colTipo;
    @FXML private TableColumn<Clase, String> colDetalle;
    @FXML private TableColumn<Clase, String> colFecha;
    @FXML private TableColumn<Clase, String> colDuracion;
    @FXML private TableColumn<Clase, String> colInstructor;
    @FXML private TableColumn<Clase, String> colEstado;
    @FXML private TableColumn<Clase, String> colPrecio;

    private final ObservableList<Clase> clases = FXCollections.observableArrayList();
    private final FilteredList<Clase> clasesFiltradas = new FilteredList<>(clases, c -> true);
    private ClaseRepository repository;

    @FXML
    private void initialize() {
        colCodigo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCodigo()));
        colNombre.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNombre()));
        colTipo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTipo()));
        colDetalle.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getDetalle()));
        colFecha.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getFecha().format(FORMATO_FECHA)));
        colDuracion.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getDuracionMinutos() + " min"));
        colInstructor.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getInstructor().getNombre()));
        colEstado.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getEstado().toString()));
        // Polimorfismo: cada subtipo calcula su propio precio
        colPrecio.setCellValueFactory(d -> new SimpleStringProperty(FORMATO_MONEDA.format(d.getValue().calcularPrecio())));

        tablaClases.setItems(clasesFiltradas);

        // Filtrado dinámico: se actualiza con cada cambio en el campo de búsqueda
        txtBuscar.textProperty().addListener((obs, anterior, nuevo) ->
                clasesFiltradas.setPredicate(clase -> coincide(clase, nuevo)));
    }

    private boolean coincide(Clase clase, String texto) {
        if (texto == null || texto.isBlank()) {
            return true;
        }
        String filtro = texto.trim().toLowerCase();
        return clase.getCodigo().toLowerCase().contains(filtro)
                || clase.getNombre().toLowerCase().contains(filtro)
                || clase.getTipo().toLowerCase().contains(filtro)
                || clase.getInstructor().getNombre().toLowerCase().contains(filtro);
    }

    public void setRepository(ClaseRepository repository) {
        this.repository = repository;
        cargarClases();
    }

    private void cargarClases() {
        try {
            clases.setAll(repository.listarClases());
        } catch (PersistenciaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    @FXML
    private void onNueva() {
        abrirFormulario(null);
    }

    @FXML
    private void onEditar() {
        Clase seleccionada = obtenerSeleccion();
        if (seleccionada != null) {
            abrirFormulario(seleccionada);
        }
    }

    private Clase obtenerSeleccion() {
        Clase seleccionada = tablaClases.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta(Alert.AlertType.INFORMATION, "Seleccione una clase de la tabla.");
        }
        return seleccionada;
    }

    @FXML
    private void onEliminar() {
        Clase seleccionada = obtenerSeleccion();
        if (seleccionada == null) {
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Eliminar la clase " + seleccionada.getCodigo() + "?", ButtonType.OK, ButtonType.CANCEL);
        confirmacion.setHeaderText(null);
        if (confirmacion.showAndWait().filter(boton -> boton == ButtonType.OK).isPresent()) {
            try {
                repository.eliminar(seleccionada.getCodigo());
            } catch (PersistenciaException e) {
                mostrarAlerta(Alert.AlertType.ERROR, e.getMessage());
            }
            cargarClases();
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String mensaje) {
            Alert alerta = new Alert(tipo, mensaje, ButtonType.OK);
            alerta.setHeaderText(null);
            alerta.showAndWait();
    }

    @FXML
    private void onAvanzarEstado() {
        Clase seleccionada = obtenerSeleccion();
        if (seleccionada == null) {
            return;
        }
        try {
            repository.avanzarEstado(seleccionada);
        } catch (ReglaNegocioException e) {
            mostrarAlerta(Alert.AlertType.WARNING, e.getMessage());
        } catch (PersistenciaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, e.getMessage());
        }
        cargarClases();
    }

    private void abrirFormulario(Clase clase) {
        try {
            List<Instructor> instructores = repository.listarInstructores();

            FXMLLoader cargador = new FXMLLoader(getClass().getResource("/view/formulario.fxml"));
            Parent raiz = cargador.load();
            FormularioController formulario = cargador.getController();
            formulario.inicializarDatos(repository, instructores, clase);

            Scene escena = new Scene(raiz);
            escena.getStylesheets().add(getClass().getResource("/css/estilos.css").toExternalForm());
            Stage ventana = new Stage();
            ventana.initModality(Modality.APPLICATION_MODAL);
            ventana.initOwner(tablaClases.getScene().getWindow());
            ventana.setTitle(clase == null ? "Nueva clase" : "Editar clase");
            ventana.setScene(escena);
            ventana.showAndWait();

            // Datos devueltos por el formulario
            if (formulario.getResultado() != null) {
                cargarClases();
            }
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "No se pudo abrir el formulario: " + e.getMessage());
        } catch (PersistenciaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, e.getMessage());
        }
    }
}
