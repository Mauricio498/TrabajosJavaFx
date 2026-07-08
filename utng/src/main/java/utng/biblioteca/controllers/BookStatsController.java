package utng.biblioteca.controllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class BookStatsController implements Initializable {

    @FXML
    private Label lblTotalBooks;

    @FXML
    private Label lblAvailableBooks;

    @FXML
    private Label lblLoanedBooks;

    @FXML
    private Label lblOverdueBooks;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        lblTotalBooks.setText("1284");
        lblAvailableBooks.setText("1206");
        lblLoanedBooks.setText("74");
        lblOverdueBooks.setText("5");

    }

}