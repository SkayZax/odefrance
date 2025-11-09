package fr.univartois.butinfo.odefrance.controller;

import fr.univartois.butinfo.odefrance.model.client.Client;
import fr.univartois.butinfo.odefrance.model.client.ClientEntreprise;
import fr.univartois.butinfo.odefrance.model.client.ClientEtablissementPublic;
import fr.univartois.butinfo.odefrance.model.client.ClientParticulier;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Contrôleur pour la gestion des interactions avec les clients dans l'application.
 */
public class ControllerClient {

    @FXML
    private TextField adresseField;

    @FXML
    private TextField codeField;

    @FXML
    private TextField dateInscriptionField;

    @FXML
    private TextField fideliteField;

    @FXML
    private ListView<Client> listViewClient;

    @FXML
    private TextField mailField;

    @FXML
    private TextField nomField;

    @FXML
    private TextField prenomField;

    @FXML
    private TextField telephoneField;

    @FXML
    private Label detailsClient;

    private List<Client> clients;

    @FXML
    private Button ajoutBoutton;

    @FXML
    private Button editBoutton;

    @FXML
    private Button deleteBoutton;

    /**
     * Définit la liste des clients et met à jour la ListView.
     *
     * @param clients La liste des clients à définir.
     */
    public void setClients(List<Client> clients) {
        this.clients = clients;
        listViewClient.getItems().setAll(clients);
    }

    /**
     * Ajoute une liste de clients à la ListView.
     *
     * @param clients La liste des clients à ajouter.
     */
    public void setListeClients(List<Client> clients) {
        listViewClient.getItems().addAll(clients);
    }

    /**
     * Affiche les détails du client sélectionné dans les champs de texte.
     *
     * @param client Le client dont les détails doivent être affichés.
     */
    private void afficherDetailsClient(Client client) {
        if (client != null) {
            mailField.setText(client.getEmail());
            telephoneField.setText(client.getTelephone());
            fideliteField.setText(String.valueOf(client.getPointsFidelite()));

            if (client instanceof ClientParticulier cp) {
                prenomField.setText(cp.getPrenom());
                nomField.setText(cp.getNom());
            } else {
                prenomField.setText("");
                nomField.setText("");
            }
        }
    }

    /**
     * Initialise le contrôleur et configure la ListView des clients.
     */
    @FXML
    public void initialize() {
        if (clients == null) {
            clients = new ArrayList<>();
        }

        listViewClient.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> afficherDetailsClient(newValue)
        );

        listViewClient.setCellFactory(list -> new ListCell<Client>() {
            @Override
            protected void updateItem(Client client, boolean empty) {
                super.updateItem(client, empty);
                if (empty || client == null) {
                    setText(null);
                } else if (client instanceof ClientParticulier cp) {
                    setText(cp.getNom() + " " + cp.getPrenom());
                } else {
                    setText("");
                }
            }
        });

        deleteBoutton.setOnAction(event -> supprimerClient());
    }

    /**
     * Supprime le client sélectionné après confirmation.
     */
    private void supprimerClient() {
        Client clientSelectionne = listViewClient.getSelectionModel().getSelectedItem();
        if (clientSelectionne != null) {
            Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
            confirmation.setTitle("Confirmation de suppression");
            confirmation.setContentText("Voulez-vous vraiment supprimer ce client ?");

            confirmation.showAndWait().ifPresent(response -> {
                if (response == ButtonType.OK) {
                    clients.remove(clientSelectionne);
                    listViewClient.getItems().remove(clientSelectionne);
                    viderChamps();
                }
            });
        }
    }

    /**
     * Ajoute un nouveau client à la liste et met à jour la ListView.
     *
     * @param client Le client à ajouter.
     */
    public void ajouterClient(Client client) {
        if (client != null) {
            clients.add(client);
            listViewClient.getItems().add(client);
        }
    }

    /**
     * Modifie un client existant dans la liste et rafraîchit la ListView.
     *
     * @param ancienClient Le client à remplacer.
     * @param nouveauClient Le nouveau client à ajouter.
     */
    public void modifierClient(Client ancienClient, Client nouveauClient) {
        int index = clients.indexOf(ancienClient);
        if (index != -1) {
            clients.set(index, nouveauClient);
            rafraichirListe();
        }
    }

    /**
     * Rafraîchit la ListView et efface les champs de texte.
     */
    private void rafraichirListe() {
        listViewClient.getItems().setAll(clients);
        viderChamps();
    }

    /**
     * Efface tous les champs de texte.
     */
    private void viderChamps() {
        nomField.setText("");
        prenomField.setText("");
        mailField.setText("");
        telephoneField.setText("");
        adresseField.setText("");
        codeField.setText("");
        fideliteField.setText("");
        dateInscriptionField.setText("");
    }
}