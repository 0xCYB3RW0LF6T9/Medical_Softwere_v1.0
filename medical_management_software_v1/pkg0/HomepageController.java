/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package medical_management_software_v1.pkg0;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;

/**
 * FXML Controller class
 *
 * @author CYB3R_W0LF
 */
public class HomepageController implements Initializable {

    @FXML
    private AnchorPane mainContent;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        Pane pane = null;
        try {
            pane = FXMLLoader.load(getClass().getResource("addDoctor.fxml"));
        } catch (IOException ex) {
            System.getLogger(HomepageController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        mainContent.getChildren().setAll(pane);
    }    

    @FXML
    private void addDoctorOnAction(ActionEvent event) throws IOException {
        Pane pane = FXMLLoader.load(getClass().getResource("addDoctor.fxml"));
        mainContent.getChildren().setAll(pane);
        
        
        
    }

    @FXML
    private void viewAllDoctorOnAction(ActionEvent event) throws IOException {
        Pane pane = FXMLLoader.load(getClass().getResource("viewAllDoctors.fxml"));
        mainContent.getChildren().setAll(pane);
    }

    @FXML
    private void adPatientOnAction(ActionEvent event) throws IOException {
        Pane pane = FXMLLoader.load(getClass().getResource("addPatient.fxml"));
        mainContent.getChildren().setAll(pane);
        
    }

    @FXML
    private void viewAllPatientOnAction(ActionEvent event) throws IOException {
         Pane pane = FXMLLoader.load(getClass().getResource("viewAllpatient.fxml"));
        mainContent.getChildren().setAll(pane);
    }
    
}
