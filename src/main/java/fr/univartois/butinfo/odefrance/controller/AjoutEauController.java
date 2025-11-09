package fr.univartois.butinfo.odefrance.controller;

import fr.univartois.butinfo.odefrance.model.stock.StockEau;
import fr.univartois.butinfo.odefrance.model.stock.StockGlobal;
import fr.univartois.butinfo.odefrance.model.stock.Categorie;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.lang.reflect.Field;

/**
 * Contrôleur pour l'ajout et le retrait d'eau dans le stock global.
 */
public class AjoutEauController {

    private StockGlobal stockGlobal;

    @FXML
    private ComboBox<String> nomEauComboBox;

    @FXML
    private TextField quantiteField;

    /**
     * Initialise le contrôleur et remplit le ComboBox avec les catégories d'eau disponibles.
     */
    @FXML
    public void initialize() {
        // Remplit le ComboBox avec les types d'eau disponibles
        nomEauComboBox.getItems().addAll(
                Categorie.EAU_PLATE.toString(),
                Categorie.EAU_GAZEUSE.toString()
        );
    }

    /**
     * Définit le stock global pour ce contrôleur.
     *
     * @param stockGlobal Le stock global à définir.
     */
    public void setStockGlobal(StockGlobal stockGlobal) {
        this.stockGlobal = stockGlobal;
    }

    /**
     * Ajoute une quantité d'eau au stock global.
     *
     * @param event L'événement déclenché par l'ajout d'eau.
     */
    @FXML
    private void ajouterEau(ActionEvent event) {
        if (stockGlobal == null) {
            Alert alert = new Alert(AlertType.ERROR, "Stock global non initialisé.");
            alert.showAndWait();
            return;
        }

        String nom = nomEauComboBox.getValue();
        if (nom != null) {
            nom = nom.toLowerCase();
        }
        String quantiteStr = quantiteField.getText();

        try {
            int quantite = Integer.parseInt(quantiteStr);
            if (nom == null || nom.isEmpty() || quantite <= 0) {
                throw new IllegalArgumentException("Données invalides");
            }

            // Cherche dans les stocks existants
            boolean stockTrouve = false;
            for (StockEau stock : stockGlobal.getStocks()) {
                if (stock.getCategorie() != null &&
                        stock.getCategorie().toString().toLowerCase().equals(nom)) {
                    stock.deltaQuantity(quantite);
                    stockTrouve = true;
                    break;
                }
            }

            // Si aucun stock n'est trouvé, crée un nouveau
            if (!stockTrouve) {
                StockEau nouvelleEau = new StockEau();
                try {
                    Field categorieField = StockEau.class.getDeclaredField("categorie");
                    categorieField.setAccessible(true);

                    for (Categorie cat : Categorie.values()) {
                        if (cat.toString().toLowerCase().equals(nom)) {
                            categorieField.set(nouvelleEau, cat);
                            nouvelleEau.deltaQuantity(quantite);
                            stockGlobal.add(nouvelleEau);
                            break;
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            retourStockEau(event);

        } catch (NumberFormatException e) {
            Alert alert = new Alert(AlertType.ERROR, "Quantité invalide.");
            alert.showAndWait();
        } catch (IllegalArgumentException e) {
            Alert alert = new Alert(AlertType.ERROR, "Veuillez remplir tous les champs correctement.");
            alert.showAndWait();
        }
    }

    /**
     * Retire une quantité d'eau du stock global.
     *
     * @param event L'événement déclenché par le retrait d'eau.
     */
    @FXML
    private void retirerEau(ActionEvent event) {
        if (stockGlobal == null) {
            Alert alert = new Alert(AlertType.ERROR, "Stock global non initialisé.");
            alert.showAndWait();
            return;
        }

        String nom = nomEauComboBox.getValue();
        if (nom != null) {
            nom = nom.toLowerCase();
        }
        String quantiteStr = quantiteField.getText();

        try {
            int quantite = Integer.parseInt(quantiteStr);
            if (nom == null || nom.isEmpty() || quantite <= 0) {
                throw new IllegalArgumentException("Données invalides");
            }

            // Cherche dans les stocks existants
            boolean stockTrouve = false;
            for (StockEau stock : stockGlobal.getStocks()) {
                if (stock.getCategorie() != null &&
                        stock.getCategorie().toString().toLowerCase().equals(nom)) {
                    if (stock.getQuantite() >= quantite) {
                        stock.deltaQuantity(-quantite);
                        stockTrouve = true;
                    } else {
                        Alert alert = new Alert(AlertType.ERROR, "Quantité insuffisante en stock.");
                        alert.showAndWait();
                        return;
                    }
                    break;
                }
            }

            if (!stockTrouve) {
                Alert alert = new Alert(AlertType.ERROR, "Cette eau n'existe pas dans le stock.");
                alert.showAndWait();
                return;
            }

            retourStockEau(event);

        } catch (NumberFormatException e) {
            Alert alert = new Alert(AlertType.ERROR, "Quantité invalide.");
            alert.showAndWait();
        } catch (IllegalArgumentException e) {
            Alert alert = new Alert(AlertType.ERROR, "Veuillez remplir tous les champs correctement.");
            alert.showAndWait();
        }
    }

    /**
     * Retourne à la vue du stock d'eau.
     *
     * @param event L'événement déclenché par le retour à la vue du stock d'eau.
     */
    @FXML
    private void retourStockEau(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr/univartois/butinfo/odefrance/view/stock-eau-view.fxml"));
            Parent root = loader.load();
            StockEauViewController controller = loader.getController();
            controller.setStockGlobal(this.stockGlobal);

            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Stock d'eaux");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}