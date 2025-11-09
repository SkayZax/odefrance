/**
 * Ce logiciel est distribué à des fins éducatives.
 *
 * Il est fourni "tel quel", sans garantie d'aucune sorte, explicite
 * ou implicite, notamment sans garantie de qualité marchande, d'adéquation
 * à un usage particulier et d'absence de contrefaçon.
 * En aucun cas, les auteurs ou titulaires du droit d'auteur ne seront
 * responsables de tout dommage, réclamation ou autre responsabilité, que ce
 * soit dans le cadre d'un contrat, d'un délit ou autre, en provenance de,
 * consécutif à ou en relation avec le logiciel ou son utilisation, ou avec
 * d'autres éléments du logiciel.
 *
 * (c) 2022-2025 Romain Wallon - Université d'Artois.
 * Tous droits réservés.
 */

package fr.univartois.butinfo.odefrance;

import java.io.IOException;

import fr.univartois.butinfo.odefrance.controller.ApplicationController;
import fr.univartois.butinfo.odefrance.controller.ApplicationFacade;
import fr.univartois.butinfo.odefrance.model.stock.StockGlobal;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * La classe Application illustre le fonctionnement d'une application JavaFX.
 */
public class Application extends javafx.application.Application {

    /**
     * Cette méthode initialise l'affichage de la fenêtre de l'application.
     *
     * @param stage La fenêtre de l'application, initialement vide.
     * @throws IOException Si le fichier FXML ne peut pas être chargé.
     */
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("view/application-view.fxml"));
        Parent viewContent = fxmlLoader.load();

        ApplicationController controller = fxmlLoader.getController();
        ApplicationFacade applicationFacade = new ApplicationFacade();
        controller.setApplicationFacade(applicationFacade);
        ApplicationFacade.setApplicationController(controller);

        ApplicationFacade.addClient();
        ApplicationFacade.addEaux();

        Scene scene = new Scene(viewContent, 320, 240);
        stage.setScene(scene);

        stage.setTitle("OdeFrance - v1.0");
        stage.setWidth(640);
        stage.setHeight(440);

        stage.show();
    }

    /**
     * Cette méthode exécute l'application JavaFX.
     *
     * @param args Les arguments de la ligne de commande (non utilisés).
     */
    public static void main(String[] args) {
        launch();
    }
}