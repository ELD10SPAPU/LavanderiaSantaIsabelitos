package com.santaisabelitos.view;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import com.santaisabelitos.controller.PedidoController;
import com.santaisabelitos.model.PedidoPrenda;
import com.santaisabelitos.model.RopaCama;
import com.santaisabelitos.model.RopaDiaria;
import com.santaisabelitos.model.TrajeFormal;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.util.StringConverter;

public class PedidoView {
    
    private PedidoController controller;
    private TableView<PedidoPrenda> tablaPedido;
    private ObservableList<PedidoPrenda> listaPedidos = FXCollections.observableArrayList(); //documentar

    private static final List<String> ESTADOS = List.of("RECIBIDO", "EN PROCESO", "LISTO", "ENTREGADO"); //documentar

    //tipo, fechaIngreso, estado, observaciones, nombreCliente
    private ComboBox<String> cmbTipo;
    private DatePicker dtpFechaIngreso;
    private ComboBox<String> cmbEstado;
    private TextField txtObservaciones;
    private TextField txtNombreCliente;

    //tamano, esPlumonAlcolchado
    private VBox panelRopaCama;
    private ComboBox<String> cmbTamano;
    private CheckBox chkEsPlumonAlcolchado;

    //pesoKg, tipoDetergente
    private VBox panelRopaDiaria;
    private TextField txtPesoKg;
    private ComboBox<String> cmbTipoDetergente;

    //cantidadPiezas, tipoTela
    private VBox panelTrajeFormal;
    private TextField txtCantidadPiezas;
    private ComboBox<String> cmbTipoTela;

    private Label lblEstado;

    private int idSeleccionado = -1;
    private PedidoPrenda pedidoSeleccionado = null; //documentar

    public PedidoView(){
        this.controller = new PedidoController();
    }

    public void setController(PedidoController controller){
        this.controller = controller;
    }

    public Scene crearEscena(){
        VBox panelFormulario = crearPanelFormulario();
        VBox panelTabla = crearPanelTabla();

        HBox.setHgrow(panelTabla, Priority.ALWAYS);

        HBox raiz = new HBox(20,panelFormulario,panelTabla);
        raiz.setPadding(new Insets(20));

        return new Scene(raiz,1020,560);
    }

    private VBox crearPanelFormulario(){
        Label lblTitulo = new Label("Lavanderia 'Santa Isabelitos' - Pedidos");
        lblTitulo.setStyle("-fx-font-size: 17px; -fx-font-weight: bold;");

        cmbTipo = new ComboBox<>();
        cmbTipo.getItems().addAll("ROPA CAMA", "ROPA DIARIA", "TRAJE FORMAL");
        cmbTipo.setValue("ROPA CAMA");
        cmbTipo.setMaxWidth(Double.MAX_VALUE);

        dtpFechaIngreso = new DatePicker(LocalDate.now());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        dtpFechaIngreso.setConverter(new StringConverter<LocalDate>(){
            @Override
            public String toString(LocalDate date) {
                return (date != null) ? formatter.format(date) : "";
            }
            @Override
            public LocalDate fromString(String string) {
                return (string != null && !string.isEmpty()) ? LocalDate.parse(string, formatter): null;
            }  
        });
        
        dtpFechaIngreso.setMaxWidth(Double.MAX_VALUE); //documentar

        cmbEstado = new ComboBox<>();
        cmbEstado.getItems().addAll(ESTADOS);
        cmbEstado.setValue("RECIBIDO");
        cmbEstado.setMaxWidth(Double.MAX_VALUE);

        txtObservaciones = new TextField();
        txtObservaciones.setPromptText("Max. 120 caracteres"); //documentar antes estaba vacio

        txtNombreCliente = new TextField();
        txtNombreCliente.setPromptText("Nombre del cliente");
        
        //tamano, esPlumonAlcolchado
        cmbTamano = new ComboBox<>();
        cmbTamano.getItems().addAll("1 plaza", "2 plazas", "King");
        cmbTamano.setValue("King");
        cmbTamano.setMaxWidth(Double.MAX_VALUE);

        chkEsPlumonAlcolchado = new CheckBox("Es Plumon Alcolchado (+$3.000)");
        
        panelRopaCama = new VBox(6,
            new Label("Tamaño: "), cmbTamano,
            chkEsPlumonAlcolchado);

        //pesoKg, tipoDetergente

        txtPesoKg = new TextField();
        txtPesoKg.setPromptText("Ej: 12.5");

        cmbTipoDetergente = new ComboBox<>();
        cmbTipoDetergente.getItems().addAll("Estándar", "Hipoalergénico", "Suavizante Extra");
        cmbTipoDetergente.setValue("Estándar");
        cmbTipoDetergente.setMaxWidth(Double.MAX_VALUE);

        panelRopaDiaria = new VBox(6,
            new Label("Peso en Kg: "), txtPesoKg,
            new Label("Tipo de Detergente: "), cmbTipoDetergente);

        //cantidadPiezas, tipoTela
        
        txtCantidadPiezas = new TextField();
        txtCantidadPiezas.setPromptText("Entre 1 y 10"); //documentar

        cmbTipoTela = new ComboBox<>();
        cmbTipoTela.getItems().addAll("Lana","Seda","Lino","Poliéster");
        cmbTipoTela.setValue("Seda");
        cmbTipoTela.setMaxWidth(Double.MAX_VALUE); // documentar

        panelTrajeFormal = new VBox(6,
            new Label("Cantidad de Piezas: "), txtCantidadPiezas,
            new Label("Tipo de Tela"), cmbTipoTela
        );
        actualizarVisibilidadTipo();
        cmbTipo.setOnAction(e -> actualizarVisibilidadTipo());

        Button btnGuardar = new Button("Guardar");
        Button btnActualizar = new Button("Actualizar");
        Button btnEliminar = new Button("Eliminar");
        Button btnLimpiar = new Button("Limpiar");
        
        btnGuardar.setOnAction(e -> accionGuardar());
        btnActualizar.setOnAction(e -> accionActualizar());
        btnEliminar.setOnAction(e -> accionEliminar());
        btnLimpiar.setOnAction(e -> limpiarFormulario());
        HBox filaBotones = new HBox(8, btnGuardar, btnActualizar, btnEliminar, btnLimpiar);

        lblEstado = new Label("Listo.");
        lblEstado.setWrapText(true);

        VBox panel = new VBox(8,
            lblTitulo,
            new Label("Tipo de Pedido: "), cmbTipo,
            new Label("Fecha de Ingreso: "), dtpFechaIngreso,
            new Label("Estado: "), cmbEstado,
            new Label("Observaciones: "), txtObservaciones,
            new Label("Nombre cliente: "), txtNombreCliente,
            panelRopaCama,
            panelRopaDiaria,
            panelTrajeFormal,
            filaBotones,
            lblEstado);
        panel.setPrefWidth(330);
        return panel;
    }

    private VBox crearPanelTabla(){
        Label lblSubtitulo = new Label("Pedidos Registrados en Oracle");
        lblSubtitulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold");
        
        tablaPedido = new TableView<>(listaPedidos);

        TableColumn<PedidoPrenda, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colId.setPrefWidth(50);

        TableColumn<PedidoPrenda, String> colTipo = new TableColumn<>("Tipo");
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colTipo.setPrefWidth(115);

        TableColumn<PedidoPrenda, String> colFecha = new TableColumn<>("Fecha Ingreso");
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fechaIngreso"));
        colFecha.setPrefWidth(110);

        TableColumn<PedidoPrenda, String> colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colEstado.setPrefWidth(115);

        TableColumn<PedidoPrenda, String> colObservaciones = new TableColumn<>("Observaciones");
        colObservaciones.setCellValueFactory(new PropertyValueFactory<>("observaciones"));
        colObservaciones.setPrefWidth(130);

        TableColumn<PedidoPrenda, String> colCliente = new TableColumn<>("Cliente");
        colCliente.setCellValueFactory(new PropertyValueFactory<>("nombreCliente"));
        colCliente.setPrefWidth(115);

        TableColumn<PedidoPrenda, String> colDetalle = new TableColumn<>("Detalle");
        colDetalle.setCellValueFactory(new PropertyValueFactory<>("detalle"));
        colDetalle.setPrefWidth(210);

        TableColumn<PedidoPrenda, String> colPago = new TableColumn<>("Monto Final ($)");
        colPago.setCellValueFactory(cd -> {
            try {
                return new SimpleStringProperty(String.format("$%,.0f", cd.getValue().calcularCostoTotal()));
            } catch (Exception ex) {
                return new SimpleStringProperty("Error"); //documentar
            }
        });
        colPago.setPrefWidth(120);


        tablaPedido.getColumns().add(colId);
        tablaPedido.getColumns().add(colTipo);
        tablaPedido.getColumns().add(colFecha);
        tablaPedido.getColumns().add(colEstado);
        tablaPedido.getColumns().add(colObservaciones);
        tablaPedido.getColumns().add(colCliente);
        tablaPedido.getColumns().add(colDetalle);
        tablaPedido.getColumns().add(colPago);

        //----------------------------------------------------------------------------------
        tablaPedido.setRowFactory(tv -> new TableRow<PedidoPrenda>(){
        @Override   
        protected void updateItem(PedidoPrenda item, boolean empty){
            super.updateItem(item, empty);
            if (empty || item == null) {
                setStyle("");
                return;
            }
            switch (item.getEstado().toUpperCase()) {
                case "RECIBIDO" -> setStyle("-fx-background-color: #dbeafe;");
                case "EN PROCESO" -> setStyle("-fx-background-color: #fef9c3;");
                case "LISTO" -> setStyle("-fx-background-color: #dcfce7;");
                case "ENTREGADO" -> setStyle("-fx-background-color: #e5e7eb; -fx-text-fill: #6b7280;");
                
                default -> setStyle("");
                    
            }
        }
    });//diferenciación visual por estado (color de cada fila)



        tablaPedido.getSelectionModel().selectedItemProperty().addListener((obs,anterior,seleccionado) -> {
            if (seleccionado != null){
                pedidoSeleccionado = seleccionado;
                idSeleccionado = seleccionado.getId();
                cmbTipo.setValue(seleccionado.getTipo());
                cmbEstado.setValue(seleccionado.getEstado().toUpperCase());
                actualizarVisibilidadTipo();

                try {
                    String f = seleccionado.getFechaIngreso();
                    dtpFechaIngreso.setValue(LocalDate.parse(f.substring(0, 10)));
                }catch (Exception e){
                    dtpFechaIngreso.setValue(null);
                }

                txtObservaciones.setText(seleccionado.getObservaciones());
                txtNombreCliente.setText(seleccionado.getNombreCliente());

                if (seleccionado instanceof RopaCama ropaCama){
                    cmbTamano.setValue(ropaCama.getTamano());
                    chkEsPlumonAlcolchado.setSelected(ropaCama.isEsPlumonAlcolchado());

                } else if (seleccionado instanceof RopaDiaria ropaDiaria){
                    txtPesoKg.setText(String.valueOf(ropaDiaria.getPesoKg()));
                    cmbTipoDetergente.setValue(ropaDiaria.getTipoDetergente()); 

                } else if (seleccionado instanceof TrajeFormal trajeFormal){
                    txtCantidadPiezas.setText(String.valueOf(trajeFormal.getCantidadPiezas()));
                    cmbTipoTela.setValue(trajeFormal.getTipoTela());
                }

                lblEstado.setText("Editando Pedido ID #" + idSeleccionado);
            }
        });

        VBox.setVgrow(tablaPedido, Priority.ALWAYS);
        return new VBox(10, lblSubtitulo, tablaPedido);
    }
//-----------------------------------------------------------------------------------------------
    private void cargarTabla(){
        listaPedidos.setAll(controller.obtenerPedido());
    }

    private void accionGuardar(){ //documentar
        if (!validarCampos()) return;

        if (!"RECIBIDO".equals(cmbEstado.getValue())) {
            mostrarAlerta(AlertType.WARNING, "Un pedido nuevo debe iniciar en estado RECIBIDO.");
            return;
        }
        boolean ok = controller.registrarPedido(
            cmbTipo.getValue(),
            dtpFechaIngreso.getValue().toString(),
            cmbEstado.getValue(),
            txtObservaciones.getText().trim(),
            txtNombreCliente.getText().trim(),
            cmbTamano.getValue(),
            chkEsPlumonAlcolchado.isSelected(),
            leerPeso(),
            cmbTipoDetergente.getValue(),
            leerPiezas(),
            cmbTipoTela.getValue()); 

        if (ok) {
            lblEstado.setText("Pedido guardado correctamente.");
            cargarTabla();
            limpiarFormulario();
        }else {
            mostrarAlerta(AlertType.ERROR, "No se pudo guardar el pedido");
        }
        
    }

    private void accionActualizar(){
        if (pedidoSeleccionado == null) {
            mostrarAlerta(AlertType.WARNING, "Selecciona un pedido de la tabla para actualizar");
            return;
        }
        if (!validarCampos()) return ;
            
        int actual = ESTADOS.indexOf(pedidoSeleccionado.getEstado().toUpperCase());
        int nuevo = ESTADOS.indexOf(cmbEstado.getValue());
        if (nuevo != actual && nuevo != actual + 1) {
            mostrarAlerta(AlertType.WARNING, "El estado solo puede mantenerse o avanzar un paso:" 
            + ESTADOS.get(actual) + " → " + (actual + 1 < ESTADOS.size() ? ESTADOS.get(actual + 1) : "-"));
            return;
        }

        boolean ok = controller.actualizarPlan(
                idSeleccionado,
                cmbTipo.getValue(),
                dtpFechaIngreso.getValue().toString(),
                cmbEstado.getValue(),
                txtObservaciones.getText().trim(),
                txtNombreCliente.getText().trim(),
                cmbTamano.getValue(),
                chkEsPlumonAlcolchado.isSelected(),
                leerPeso(),
                cmbTipoDetergente.getValue(),
                leerPiezas(),
                cmbTipoTela.getValue());

        if (ok) {
            lblEstado.setText("Pedido #" + idSeleccionado + "actualizado.");
            cargarTabla();
            limpiarFormulario();
        }else {
            mostrarAlerta(AlertType.ERROR, "No se pudo actualiazr el pedido.");
        }

    }

    private void accionEliminar(){
        if (pedidoSeleccionado == null) {
            mostrarAlerta(AlertType.WARNING, "Selecciona un pedido de la tabla para eliminar");
            return;
        }
        if ("ENTREGADO".equalsIgnoreCase(pedidoSeleccionado.getEstado())) {
            mostrarAlerta(AlertType.INFORMATION, "El pedido ya fue ENTREGADO y no se puede eliminar");
            return; 
        }

        Alert confirmacion = new Alert(AlertType.CONFIRMATION, "¿ELminar el pedido #" + idSeleccionado + "?");
        confirmacion.setHeaderText(null);
        if (confirmacion.showAndWait().orElse(null) != javafx.scene.control.ButtonType.OK) {
            return;
        }

        if (controller.eliminarPedido(idSeleccionado)) {
            lblEstado.setText("Pedido eliminado.");
            cargarTabla();
            limpiarFormulario();
        }else {
            mostrarAlerta(AlertType.ERROR, "No se pudo eliminar el pedido.");
        }
    }

    private void limpiarFormulario(){
        idSeleccionado = -1;
        pedidoSeleccionado = null;
        tablaPedido.getSelectionModel().clearSelection();

        cmbTipo.setValue("ROPA CAMA");
        dtpFechaIngreso.setValue(LocalDate.now());
        cmbEstado.setValue("RECIBIDO");
        txtObservaciones.clear();
        txtNombreCliente.clear();

        cmbTamano.setValue("King");
        chkEsPlumonAlcolchado.setSelected(false);

        txtPesoKg.clear();
        cmbTipoDetergente.setValue("Estándar");

        txtCantidadPiezas.clear();
        cmbTipoTela.setValue("Seda");

        actualizarVisibilidadTipo();
        lblEstado.setText("Listo.");
    }
//----------------------------------------------------------------------------------------------------

private boolean validarCampos(){
    if (dtpFechaIngreso.getValue() == null) {
        mostrarAlerta(AlertType.WARNING, "Ingresa una fecha válida (yyyy-MM-dd).");
        return false;
    }
    if (txtNombreCliente.getText().isBlank()) {
        mostrarAlerta(AlertType.WARNING, "El nombre del cliente es obligatorio");
        return  false;
    }
    if (txtObservaciones.getText().length() > 120) {
        mostrarAlerta(AlertType.WARNING, "Las observaciones no pueden superar 120 caracteres.");
        return false;
    }
    
    String tipo = cmbTipo.getValue();
    if ("ROPA DIARIA".equals(tipo)) {
        double peso = leerPeso();
        if (peso < 1.0 || peso > 30.0) {
            mostrarAlerta(AlertType.WARNING, "El peso debe estar entre 1.0 y 30.0 kg.");
            return false;
        }
    }else if ("TRAJE FORMAL".equals(tipo)) {
        int piezas = leerPiezas();
        if (piezas < 1 || piezas > 10) {
            mostrarAlerta(AlertType.WARNING, "La cantidad de piezas debe estar entre 1 y 10.");
            return false;
        }
    }
    return true;
}


private double leerPeso(){
    try {
        return Double.parseDouble(txtPesoKg.getText().trim().replace(',', '.'));
    } catch (NumberFormatException e) {
        return -1;
    }
}


private int leerPiezas(){
    try {
        return Integer.parseInt(txtCantidadPiezas.getText().trim());
    } catch (NumberFormatException e) {
        return -1;
    }
}


private void mostrarAlerta(AlertType tipo, String mensaje){
    Alert alerta = new  Alert(tipo, mensaje);
    alerta.setHeaderText(null);
    alerta.showAndWait();
}

//------------------------------------------------------------------------------------------------------------
    private void actualizarVisibilidadTipo(){

        boolean esRopaCama = "ROPA CAMA".equals(cmbTipo.getValue());
        boolean esRopaDiaria = "ROPA DIARIA".equals(cmbTipo.getValue());
        boolean esTrajeFormal = "TRAJE FORMAL".equals(cmbTipo.getValue());

        panelRopaCama.setVisible(esRopaCama);
        panelRopaCama.setManaged(esRopaCama);
        panelRopaDiaria.setVisible(esRopaDiaria);
        panelRopaDiaria.setManaged(esRopaDiaria);
        panelTrajeFormal.setVisible(esTrajeFormal);
        panelTrajeFormal.setManaged(esTrajeFormal);
    }
}
