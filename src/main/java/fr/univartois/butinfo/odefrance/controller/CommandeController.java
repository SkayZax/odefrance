package fr.univartois.butinfo.odefrance.controller;

import fr.univartois.butinfo.odefrance.model.commande.Commande;
import fr.univartois.butinfo.odefrance.model.commande.LigneDeCommande;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

/**
 * Contrôleur pour la gestion des commandes dans l'application.
 */
public class CommandeController {

    @FXML
    private ListView<Commande> commandeList;

    @FXML
    private ListView<LigneDeCommande> lignesCommandeList;

    @FXML
    private Label clientInfoLabel;

    @FXML
    private TextArea detailsCommande;

    @FXML
    private Label totalLabel;

    @FXML
    private Button ajouterButton;

    @FXML
    private Button modifierButton;

    @FXML
    private Button supprimerButton;

    private ObservableList<Commande> commandes;

    /**
     * Initialise le contrôleur et configure les ListView des commandes.
     */
    @FXML
    public void initialize() {
        commandeList.setItems(ApplicationFacade.getBaseCommandes());
        commandeList.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> updateCommandeDetails(newVal));

        commandeList.setCellFactory(param -> new ListCell<Commande>() {
            @Override
            protected void updateItem(Commande item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText("Commande #" + item.getId() + " - Client: " + item.getClient().getCode());
                }
            }
        });
    }

    /**
     * Gère l'ajout d'une nouvelle commande en ouvrant la vue de sélection du client.
     */
    @FXML
    void handleAjout() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr/univartois/butinfo/odefrance/view/selectionner-client-view.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ajouterButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            afficherErreur("Erreur", "Impossible d'ouvrir la vue de sélection du client");
        }
    }

    /**
     * Gère la suppression de la commande sélectionnée après confirmation.
     */
    @FXML
    public void handleSupprimer() {
        Commande commandeSelectionnee = commandeList.getSelectionModel().getSelectedItem();
        if (commandeSelectionnee == null) {
            afficherErreur("Aucune sélection", "Veuillez sélectionner une commande à supprimer");
            return;
        }

        Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmationAlert.setTitle("Confirmation de suppression");
        confirmationAlert.setContentText("Êtes-vous sûr de vouloir supprimer cette commande ?");

        confirmationAlert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                ApplicationFacade.supprimerCommande(commandeSelectionnee);
                commandes.remove(commandeSelectionnee);
                lignesCommandeList.getItems().clear();
                clientInfoLabel.setText("");
                totalLabel.setText("");
                detailsCommande.setText("");
            }
        });
    }

    /**
     * Gère la modification de la commande sélectionnée en ouvrant la vue de modification.
     */
    @FXML
    void handleModifier() {
        Commande commandeSelectionnee = commandeList.getSelectionModel().getSelectedItem();
        if (commandeSelectionnee == null) {
            afficherErreur("Aucune sélection", "Veuillez sélectionner une commande à modifier");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr/univartois/butinfo/odefrance/view/ajouter-commande-view.fxml"));
            Parent root = loader.load();

            AjouterCommandeController controller = loader.getController();
            controller.setCommandeExistante(commandeSelectionnee);

            Stage stage = (Stage) modifierButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            afficherErreur("Erreur", "Impossible d'ouvrir la vue de modification");
        }
    }

    /**
     * Met à jour les détails de la commande sélectionnée dans l'interface utilisateur.
     *
     * @param commande La commande dont les détails doivent être affichés.
     */
    private void updateCommandeDetails(Commande commande) {
        if (commande != null) {
            clientInfoLabel.setText("Client : " + commande.getClient().getTypeClient() +
                    " - " + commande.getClient().getEmail());
            lignesCommandeList.setItems(FXCollections.observableArrayList(commande.getLignesDeCommande()));
            totalLabel.setText("Total : " + commande.montant() + "€");
            detailsCommande.setText("Bouteilles gratuites : " + commande.nombreBouteillesGratuites() +
                    "\nRemise : " + commande.montantDeLaRemise() + "€");
        }
    }

    /**
     * Gère l'action de validation en retournant à l'accueil.
     */
    @FXML
    private void handleValider() {
        retournerAccueil();
    }

    /**
     * Gère l'action d'annulation en retournant à l'accueil.
     */
    @FXML
    private void handleAnnuler() {
        retournerAccueil();
    }

    /**
     * Retourne à la vue d'accueil de l'application.
     */
    private void retournerAccueil() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr/univartois/butinfo/odefrance/view/application-view.fxml"));
            Parent root = loader.load();

            ApplicationController controller = loader.getController();
            ApplicationFacade applicationFacade = new ApplicationFacade();
            controller.setApplicationFacade(applicationFacade);
            ApplicationFacade.setApplicationController(controller);

            Stage stage = (Stage) ajouterButton.getScene().getWindow();
            stage.setTitle("OdeFrance - v1.0");
            stage.setWidth(640);
            stage.setHeight(440);
            stage.setMinWidth(320);
            stage.setMinHeight(240);

            Scene scene = new Scene(root, 640, 440);
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            afficherErreur("Erreur", "Impossible de retourner à l'accueil");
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

    /**
     * Définit la liste des commandes à afficher dans la ListView.
     *
     * @param commandes La liste observable des commandes à afficher.
     */
    public void setCommandes(ObservableList<Commande> commandes) {
        this.commandes = commandes;
        commandeList.setItems(this.commandes);
    }
}