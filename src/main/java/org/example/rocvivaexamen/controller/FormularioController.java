package org.example.rocvivaexamen.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import org.example.rocvivaexamen.excepcion.DatosInvalidosException;
import org.example.rocvivaexamen.excepcion.PersistenciaException;
import org.example.rocvivaexamen.excepcion.ReglaNegocioException;
import org.example.rocvivaexamen.modelo.*;
import org.example.rocvivaexamen.repositorio.ClaseRepository;

import java.time.LocalDate;
import java.util.List;

public class FormularioController {

    private static final String TIPO_GRUPAL = "Grupal";
    private static final String TIPO_PRIVADA = "Privada";

    @FXML
    private TextField txtCodigo;
    @FXML private TextField txtNombre;
    @FXML private DatePicker dpFecha;
    @FXML private TextField txtDuracion;
    @FXML private ComboBox<EstadoClase> cmbEstado;
    @FXML private ComboBox<Instructor> cmbInstructor;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private GridPane panelGrupal;
    @FXML private ComboBox<NivelClase> cmbNivel;
    @FXML private TextField txtInscritos;
    @FXML private GridPane panelPrivada;
    @FXML private TextField txtCliente;
    @FXML private ComboBox<LugarClase> cmbLugar;
    @FXML private Label lblMensaje;

    private ClaseRepository repository;
    private boolean edicion;
    private EstadoClase estadoOriginal = EstadoClase.PROGRAMADA;
    private Clase resultado;

    @FXML
    private void initialize() {
        cmbTipo.setItems(FXCollections.observableArrayList(TIPO_GRUPAL, TIPO_PRIVADA));
        cmbEstado.setItems(FXCollections.observableArrayList(EstadoClase.values()));
        cmbNivel.setItems(FXCollections.observableArrayList(NivelClase.values()));
        cmbLugar.setItems(FXCollections.observableArrayList(LugarClase.values()));

        cmbTipo.valueProperty().addListener((obs, anterior, nuevo) -> mostrarPanel(nuevo));
        cmbTipo.setValue(TIPO_GRUPAL);
        dpFecha.setValue(LocalDate.now());
    }

    private void mostrarPanel(String tipo) {
        boolean grupal = TIPO_GRUPAL.equals(tipo);
        panelGrupal.setVisible(grupal);
        panelGrupal.setManaged(grupal);
        panelPrivada.setVisible(!grupal);
        panelPrivada.setManaged(!grupal);
    }

    public void inicializarDatos(ClaseRepository repository, List<Instructor> instructores, Clase clase) {
        this.repository = repository;
        cmbInstructor.setItems(FXCollections.observableArrayList(instructores));

        if (clase == null) {
            edicion = false;
            cmbEstado.setValue(EstadoClase.PROGRAMADA);
            cmbEstado.setDisable(true);
            return;
        }

        edicion = true;
        estadoOriginal = clase.getEstado();
        txtCodigo.setText(clase.getCodigo());
        txtCodigo.setDisable(true);
        txtNombre.setText(clase.getNombre());
        dpFecha.setValue(clase.getFecha());
        txtDuracion.setText(String.valueOf(clase.getDuracionMinutos()));
        cmbEstado.setValue(clase.getEstado());
        for (Instructor instructor : cmbInstructor.getItems()) {
            if (instructor.getRut().equals(clase.getInstructor().getRut())) {
                cmbInstructor.setValue(instructor);
            }
        }
        cmbTipo.setValue(clase.getTipo());
        cmbTipo.setDisable(true);
        if (clase instanceof ClaseGrupal) {
            ClaseGrupal grupal = (ClaseGrupal) clase;
            cmbNivel.setValue(grupal.getNivel());
            txtInscritos.setText(String.valueOf(grupal.getInscritos()));
        } else if (clase instanceof ClasePrivada) {
            ClasePrivada privada = (ClasePrivada) clase;
            txtCliente.setText(privada.getCliente());
            cmbLugar.setValue(privada.getLugar());
        }
    }

    public Clase getResultado() {
        return resultado;
    }

    @FXML
    private void onGuardar() {
        try {
            Clase clase = construirClase();
            if (edicion) {
                repository.actualizar(clase);
            } else {
                repository.agregar(clase);
            }
            resultado = clase;
            cerrar();
        } catch (DatosInvalidosException | ReglaNegocioException e) {
            lblMensaje.setText(e.getMessage());
        } catch (PersistenciaException e) {
            lblMensaje.setText("Error de base de datos: " + e.getMessage());
        }
    }

    private void cerrar() {
        ((Stage) txtCodigo.getScene().getWindow()).close();
    }

    @FXML
    private void onCancelar() {
        cerrar();
    }

    private Clase construirClase() throws ReglaNegocioException, PersistenciaException {
        String codigo = txtCodigo.getText().trim();
        String nombre = txtNombre.getText().trim();
        exigir(!codigo.isEmpty(), "Debe ingresar el código de la clase (formato CLA-###).");
        exigir(!nombre.isEmpty(), "Debe ingresar el nombre de la clase.");
        exigir(dpFecha.getValue() != null, "Debe seleccionar la fecha de la clase.");
        int duracion = parsearEntero(txtDuracion.getText(),
                "La duración debe ser un número entero de minutos (30 a 180).");
        exigir(cmbInstructor.getValue() != null, "Debe seleccionar un instructor.");

        Clase clase;
        if (TIPO_GRUPAL.equals(cmbTipo.getValue())) {
            exigir(cmbNivel.getValue() != null, "Debe seleccionar el nivel de la clase grupal.");
            int inscritos = parsearEntero(txtInscritos.getText(),
                    "Los inscritos deben ser un número entero (0 a 12).");
            clase = new ClaseGrupal(codigo, nombre, dpFecha.getValue(), duracion, estadoOriginal,
                    cmbInstructor.getValue(), cmbNivel.getValue(), inscritos);
        } else {
            String cliente = txtCliente.getText().trim();
            exigir(!cliente.isEmpty(), "Debe ingresar el nombre del cliente.");
            exigir(cmbLugar.getValue() != null, "Debe seleccionar el lugar de la clase privada.");
            clase = new ClasePrivada(codigo, nombre, dpFecha.getValue(), duracion, estadoOriginal,
                    cmbInstructor.getValue(), cliente, cmbLugar.getValue());
        }
        clase.cambiarEstado(cmbEstado.getValue());
        return clase;
    }

    private int parsearEntero(String texto, String mensajeError) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new DatosInvalidosException(mensajeError);
        }
    }

    private void exigir(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new DatosInvalidosException(mensaje);
        }
    }
}
