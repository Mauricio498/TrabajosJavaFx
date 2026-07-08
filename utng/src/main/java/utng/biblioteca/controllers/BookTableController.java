package utng.biblioteca.controllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.Pagination;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.net.URL;
import java.util.ResourceBundle;

public class BookTableController implements Initializable {

    @FXML
    private TableView<?> tblBooks;

    @FXML
    private TableColumn<?, ?> colIsbn;

    @FXML
    private TableColumn<?, ?> colTitle;

    @FXML
    private TableColumn<?, ?> colAuthor;

    @FXML
    private TableColumn<?, ?> colCategory;

    @FXML
    private TableColumn<?, ?> colStatus;

    @FXML
    private TableColumn<?, ?> colActions;

    @FXML
    private Label lblRecords;

    @FXML
    private Pagination paginationBooks;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        tblBooks.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        lblRecords.setText("Mostrando 20 de 1284 libros.");

    }

}