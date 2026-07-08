package utng.biblioteca.controllers;

import javafx.fxml.FXML;

public class SidebarController {

    private MainController mainController;

    public void setMainController(MainController mainController) {
        this.mainController = mainController;
    }
    @FXML
    private void openDashboard() {

        if (mainController != null) {
            mainController.loadView("/utng/biblioteca/views/Dashboard.fxml");
        }

    }
    @FXML
    private void openBooks() {

        if (mainController != null) {
            mainController.loadView("/utng/biblioteca/views/Books.fxml");
        }

    }

}