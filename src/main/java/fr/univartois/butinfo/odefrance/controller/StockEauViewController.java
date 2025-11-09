package fr.univartois.butinfo.odefrance.controller;

import javafx.event.ActionEvent;
import fr.univartois.butinfo.odefrance.model.stock.StockEau;
import fr.univartois.butinfo.odefrance.model.stock.StockGlobal;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.util.Optional;

/**
 * Contrôleur pour la gestion de l'affichage des stocks d'eau dans l'application.
 */
public class StockEauViewController {

    private StockGlobal stockGlobal;

    @FXML
    private TableView<StockEau> tableStockEau;
    @FXML
    private TableColumn<StockEau, String> colCategorie;
    @FXML
    private TableColumn<StockEau, Integer> colQuantite;

    /**
     * Construit un nouveau StockEauViewController avec un StockGlobal par défaut.
     */
    public StockEauViewController() {
        this.stockGlobal = new StockGlobal();
    }

    /**
     * Initialise le contrôleur et configure les colonnes du tableau.
     */
    @FXML
    public void initialize() {
        colCategorie.setCellValueFactory(new PropertyValueFactory<>("categorie"));
        colQuantite.setCellValueFactory(new PropertyValueFactory<>("quantite"));
        if (stockGlobal != null) {
            tableStockEau.setItems(stockGlobal.getStocks());
        }
    }

    /**
     * Définit le StockGlobal pour ce contrôleur et met à jour la vue du tableau.
     *
     * @param stockGlobal L'instance de StockGlobal à définir.
     */
    public void setStockGlobal(StockGlobal stockGlobal) {
        this.stockGlobal = stockGlobal;
        if (tableStockEau != null && stockGlobal != null) {
            tableStockEau.setItems(stockGlobal.getStocks());
        }
    }

    /**
     * Gère la suppression d'un stock d'eau sélectionné après confirmation.
     */
    @FXML
    private void supprimerStock() {
        StockEau stockSelectionne = tableStockEau.getSelectionModel().getSelectedItem();
        if (stockSelectionne != null) {
            Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
            confirmation.setTitle("Confirmation de suppression");
            confirmation.setHeaderText(null);
            confirmation.setContentText("Voulez-vous vraiment supprimer ce stock d'eau ?");

            Optional<ButtonType> result = confirmation.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                stockGlobal.getStocks().remove(stockSelectionne);
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Aucune sélection");
            alert.setHeaderText(null);
            alert.setContentText("Veuillez sélectionner un stock à supprimer.");
            alert.showAndWait();
        }
    }

    /**
     * Ouvre la vue pour ajouter un nouveau stock d'eau.
     *
     * @param event L'événement déclenché par l'ouverture de la vue.
     * @throws Exception Si la vue ne peut pas être chargée.
     */
    @FXML
    private void ouvrirAjoutEau(ActionEvent event) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr/univartois/butinfo/odefrance/view/ajout-eau.fxml"));
        Parent root = loader.load();
        AjoutEauController controller = loader.getController();
        if (stockGlobal == null) {
            stockGlobal = new StockGlobal();
        }
        controller.setStockGlobal(stockGlobal);

        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setTitle("Ajouter une eau");
        stage.show();
    }
}