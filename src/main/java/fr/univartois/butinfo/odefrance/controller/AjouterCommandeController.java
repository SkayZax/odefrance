package fr.univartois.butinfo.odefrance.controller;

import fr.univartois.butinfo.odefrance.model.client.Client;
import fr.univartois.butinfo.odefrance.model.commande.Commande;
import fr.univartois.butinfo.odefrance.model.commande.LigneDeCommande;
import fr.univartois.butinfo.odefrance.model.stock.Eau;
import fr.univartois.butinfo.odefrance.model.stock.StockEau;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

/**
 * Contrôleur pour l'ajout et la modification des commandes dans l'application.
 */
public class AjouterCommandeController {

    @FXML
    private TextField quantiteField;

    @FXML
    private ComboBox<Eau> eauComboBox;

    @FXML
    private ListView<String> lignesCommandeList;

    @FXML
    private Button ajouterLigneButton;

    @FXML
    private Button validerButton;

    @FXML
    private Button annulerButton;

    private Commande commande;
    private boolean isModification = false;

    /**
     * Initialise le contrôleur et configure la ComboBox des eaux disponibles.
     */
    @FXML
    public void initialize() {
        ObservableList<Eau> eauxDisponibles = FXCollections.observableArrayList();
        for (StockEau stockEau : ApplicationFacade.getBaseEaux()) {
            eauxDisponibles.add(new Eau(stockEau.getCategorie().toString(), stockEau.getCategorie().toString(), 1.5));
        }

        eauComboBox.setItems(eauxDisponibles);

        eauComboBox.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Eau eau, boolean empty) {
                super.updateItem(eau, empty);
                if (empty || eau == null) {
                    setText(null);
                } else {
                    setText(eau.getMarque() + " - " + eau.getCategorie() + " (" + eau.getPrix() + "€)");
                }
            }
        });

        eauComboBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Eau eau, boolean empty) {
                super.updateItem(eau, empty);
                if (empty || eau == null) {
                    setText(null);
                } else {
                    setText(eau.getMarque() + " - " + eau.getCategorie() + " (" + eau.getPrix() + "€)");
                }
            }
        });
    }

    /**
     * Définit le client pour la nouvelle commande.
     *
     * @param client Le client associé à la commande.
     */
    public void setClient(Client client) {
        this.commande = new Commande(client);
    }

    /**
     * Définit une commande existante pour modification.
     *
     * @param commande La commande existante à modifier.
     */
    public void setCommandeExistante(Commande commande) {
        this.commande = commande;
        this.isModification = true;

        // Affiche les lignes de commande existantes
        for (LigneDeCommande ligne : commande.getLignesDeCommande()) {
            lignesCommandeList.getItems().add(
                    ligne.getQuantite() + "x " + ligne.getEau().getMarque() +
                            " - " + (ligne.getEau().getPrix() * ligne.getQuantite()) + "€"
            );
        }
    }

    /**
     * Gère l'ajout d'une ligne de commande.
     */
    @FXML
    void handleAjouterLigne() {
        try {
            Eau eauSelectionnee = eauComboBox.getValue();
            if (eauSelectionnee == null) {
                afficherErreur("Sélection requise", "Veuillez sélectionner une eau");
                return;
            }

            int quantite = Integer.parseInt(quantiteField.getText());
            if (quantite <= 0) {
                afficherErreur("Quantité invalide", "La quantité doit être supérieure à 0");
                return;
            }

            commande.addLigneCommande(eauSelectionnee, quantite);
            lignesCommandeList.getItems().add(
                    quantite + "x " + eauSelectionnee.getMarque() +
                            " - " + (eauSelectionnee.getPrix() * quantite) + "€"
            );

            quantiteField.clear();
            eauComboBox.getSelectionModel().clearSelection();

        } catch (NumberFormatException e) {
            afficherErreur("Erreur de saisie", "Veuillez entrer un nombre valide");
            System.out.println(e.toString());
        }
    }

    /**
     * Gère la validation de la commande.
     */
    @FXML
    void handleValider() {
        if (commande.getLignesDeCommande().isEmpty()) {
            afficherErreur("Commande vide", "Veuillez ajouter au moins une ligne");
            return;
        }

        if (!isModification) {
            ApplicationFacade.getBaseCommandes().add(commande);
        }
        retourVueCommandes();
    }

    /**
     * Gère l'annulation de l'ajout ou de la modification de la commande.
     */
    @FXML
    void handleAnnuler() {
        retourVueCommandes();
    }

    /**
     * Retourne à la vue des commandes.
     */
    private void retourVueCommandes() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr/univartois/butinfo/odefrance/view/commande-view.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) validerButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            afficherErreur("Erreur", "Impossible de retourner à la vue des commandes");
            System.out.println(e.toString());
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