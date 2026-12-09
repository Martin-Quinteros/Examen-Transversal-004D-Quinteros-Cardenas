package org.example.rocvivaexamen.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import org.example.rocvivaexamen.modelo.Clase;
import org.example.rocvivaexamen.repositorio.ClaseRepository;

import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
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

}
