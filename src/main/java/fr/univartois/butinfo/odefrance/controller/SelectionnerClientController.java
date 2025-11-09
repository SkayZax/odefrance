package fr.univartois.butinfo.odefrance.controller;

import fr.univartois.butinfo.odefrance.model.client.Client;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Contrôleur pour la sélection d'un client dans l'application.
 */
public class SelectionnerClientController {

    @FXML
    private ListView<Client> listClient;

    @FXML
    private Button annulerButton;

    @FXML
    private Button validerButton;

    private Client selectedClient;

    /**
     * Initialise le contrôleur et configure la ListView des clients.
     */
    @FXML
    public void initialize() {
        listClient.setItems(ApplicationFacade.getBaseClients());

        listClient.setCellFactory(param -> new ListCell<Client>() {
            @Override
            protected void updateItem(Client client, boolean empty) {
                super.updateItem(client, empty);
                if (empty || client == null) {
                    setText(null);
                } else {
                    setText(client.getCode() + " - " + client.getTypeClient() + " : " + client.getEmail());
                }
            }
        });
    }

    /**
     * Gère la validation du client sélectionné et passe à la vue d'ajout de commande.
     *
     * @throws IOException Si le fichier FXML pour la vue d'ajout de commande ne peut pas être chargé.
     */
    @FXML
    private void handleValider() throws IOException {
        selectedClient = listClient.getSelectionModel().getSelectedItem();
        if (selectedClient == null) {
            afficherErreur("Sélection requise", "Veuillez sélectionner un client");
            return;
        }

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr/univartois/butinfo/odefrance/view/ajouter-commande-view.fxml"));
        Parent root = loader.load();

        AjouterCommandeController controller = loader.getController();
        controller.setClient(selectedClient);

        Stage stage = (Stage) validerButton.getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    /**
     * Gère l'action d'annulation et retourne à la vue des commandes.
     */
    @FXML
    private void handleAnnuler() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr/univartois/butinfo/odefrance/view/commande-view.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) annulerButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            afficherErreur("Erreur", "Impossible de retourner à la vue des commandes");
        }
    }

    /**
     * Affiche une boîte de dialogue d'erreur.
     *
     * @param titre Le titre de la boîte de dialogue d'erreur.
     * @param message Le message d'erreur à afficher.
     */
    private void afficherErreur(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titre);
        alert.setContentText(message);
        alert.showAndWait();
    }
}