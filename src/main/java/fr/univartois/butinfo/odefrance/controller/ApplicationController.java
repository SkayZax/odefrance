package fr.univartois.butinfo.odefrance.controller;

import fr.univartois.butinfo.odefrance.model.stock.StockGlobal;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Contrôleur principal de l'application, gérant les interactions entre les différentes vues.
 */
public class ApplicationController {

    private static ApplicationFacade applicationFacade;

    @FXML
    private Button btnClients;

    @FXML
    private Button btnCommandes;

    @FXML
    private Button btnStocks;

    /**
     * Définit la façade de l'application pour ce contrôleur.
     *
     * @param applicationFacade La façade de l'application à définir.
     */
    public void setApplicationFacade(ApplicationFacade applicationFacade) {
        ApplicationController.applicationFacade = applicationFacade;
    }

    /**
     * Récupère la façade de l'application associée à ce contrôleur.
     *
     * @return La façade de l'application.
     */
    public ApplicationFacade getApplicationFacade() {
        return applicationFacade;
    }

    /**
     * Gère l'action du bouton pour ouvrir la vue de gestion des clients.
     */
    @FXML
    private void handleBtnClient() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr/univartois/butinfo/odefrance/view/client-view.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle("Gestion des clients");
            stage.setScene(new Scene(root, 820, 640));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Gère l'action du bouton pour ouvrir la vue de gestion des commandes.
     */
    @FXML
    private void handleBtnCommandes() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr/univartois/butinfo/odefrance/view/commande-view.fxml"));
            Parent root = loader.load();

            CommandeController commandeController = loader.getController();
            commandeController.setCommandes(ApplicationFacade.getBaseCommandes());

            Scene scene = new Scene(root);

            Stage stage = (Stage) btnCommandes.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Gestion des commandes");
            stage.setMinWidth(1150);
            stage.setMinHeight(800);
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Gère l'action du bouton pour ouvrir la vue de gestion des stocks.
     */
    @FXML
    private void handleBtnStock() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr/univartois/butinfo/odefrance/view/stock-eau-view.fxml"));
            Parent root = loader.load();

            StockEauViewController stockController = loader.getController();
            stockController.setStockGlobal(ApplicationFacade.getStockGlobal());

            Stage stage = new Stage();
            stage.setTitle("Gestion des stocks");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Initialise le contrôleur et configure les actions des boutons.
     */
    @FXML
    public void initialize() {
        btnCommandes.setOnAction(event -> handleBtnCommandes());
        btnStocks.setOnAction(event -> handleBtnStock());
        btnClients.setOnAction(event -> handleBtnClient());
    }
}