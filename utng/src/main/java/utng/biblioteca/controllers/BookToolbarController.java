package utng.biblioteca.controllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class BookToolbarController implements Initializable {

    @FXML
    private TextField txtSearch;

    @FXML
    private ComboBox<String> cmbCategory;

    @FXML
    private ComboBox<String> cmbStatus;

    @FXML
    private Button btnRefresh;

    @FXML
    private Button btnAddBook;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        cmbCategory.getItems().addAll(
                "Todas",
                "Programación",
                "Redes",
                "Base de Datos"
        );

        cmbCategory.getSelectionModel().selectFirst();

        cmbStatus.getItems().addAll(
                "Todos",
                "Disponible",
                "Prestado"
        );

        cmbStatus.getSelectionModel().selectFirst();

    }

}