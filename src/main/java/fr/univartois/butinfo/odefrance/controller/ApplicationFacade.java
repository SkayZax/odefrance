package fr.univartois.butinfo.odefrance.controller;

import fr.univartois.butinfo.odefrance.model.client.Client;
import fr.univartois.butinfo.odefrance.model.client.ClientEntreprise;
import fr.univartois.butinfo.odefrance.model.client.ClientParticulier;
import fr.univartois.butinfo.odefrance.model.commande.Commande;
import fr.univartois.butinfo.odefrance.model.stock.Eau;
import fr.univartois.butinfo.odefrance.model.stock.StockEau;
import fr.univartois.butinfo.odefrance.model.stock.StockGlobal;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * Façade pour l'application, fournissant un point d'accès centralisé aux données et fonctionnalités.
 */
public class ApplicationFacade {

    // Contrôleur
    private static ApplicationController applicationController;

    /**
     * Récupère le contrôleur de l'application.
     *
     * @return Le contrôleur de l'application.
     */
    public static ApplicationController getApplicationController() {
        return applicationController;
    }

    /**
     * Définit le contrôleur de l'application.
     *
     * @param applicationController Le contrôleur de l'application à définir.
     */
    public static void setApplicationController(ApplicationController applicationController) {
        ApplicationFacade.applicationController = applicationController;
    }

    // Base de données des clients
    private static final ObservableList<Client> baseClients = FXCollections.observableArrayList();

    /**
     * Ajoute des clients de test à la base de données des clients.
     */
    public static void addClient() {
        ClientParticulier client1 = new ClientParticulier();
        client1.setEmail("jean@test.com");
        client1.setTelephone("0123456789");

        ClientEntreprise client2 = new ClientEntreprise();
        client2.setEmail("entreprise@test.com");
        client2.setTelephone("0987654321");

        ApplicationFacade.getBaseClients().addAll(client1, client2);
    }

    /**
     * Supprime une commande de la base de données des commandes.
     *
     * @param commande La commande à supprimer.
     */
    public static void supprimerCommande(Commande commande) {
        ApplicationFacade.getBaseCommandes().remove(commande);
    }

    /**
     * Récupère la liste des clients.
     *
     * @return La liste observable des clients.
     */
    public static ObservableList<Client> getBaseClients() {
        return baseClients;
    }

    // Base de données des eaux
    private static final ObservableList<Eau> baseEaux = FXCollections.observableArrayList();

    /**
     * Récupère la liste des stocks d'eau.
     *
     * @return La liste observable des stocks d'eau.
     */
    public static ObservableList<StockEau> getBaseEaux() {
        return stockGlobal.getStocks();
    }

    /**
     * Ajoute des eaux de test à la base de données des eaux.
     */
    public static void addEaux() {
        baseEaux.addAll(
                new Eau("Evian", "Naturelle", 1.50),
                new Eau("Volvic", "Gazeuse", 1.80),
                new Eau("Vittel", "Naturelle", 1.20)
        );
    }

    // Base de données des commandes
    private static final ObservableList<Commande> baseCommandes = FXCollections.observableArrayList();

    /**
     * Récupère la liste des commandes.
     *
     * @return La liste observable des commandes.
     */
    public static ObservableList<Commande> getBaseCommandes() {
        return baseCommandes;
    }

    // Stock global
    private static final StockGlobal stockGlobal = new StockGlobal();

    /**
     * Récupère le stock global.
     *
     * @return Le stock global.
     */
    public static StockGlobal getStockGlobal() {
        return stockGlobal;
    }
}