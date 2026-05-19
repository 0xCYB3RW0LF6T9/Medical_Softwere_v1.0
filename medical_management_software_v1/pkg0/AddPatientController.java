/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package medical_management_software_v1.pkg0;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.Date;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author CYB3R_W0LF
 */
public class AddPatientController implements Initializable {
    static ObservableList <patient>list =FXCollections.observableArrayList();
    @FXML
    private TextField nameFiled;
    @FXML
    private TextField idFiled;
    @FXML
    private TextField contactField;
    @FXML
    private Label dis;
    @FXML
    private Label datedisplay;

    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
       
        
    }    

    @FXML
    private void submitOnAction(ActionEvent event) throws IOException {
     String dd = new Date().toString();
        String name,id,contact,date;
      
        name=nameFiled.getText();
        id=idFiled.getText();
        contact=contactField.getText();
        
       if(name.equals("")||id.equals("")||contact.equals(""))
       {
           dis.setText("Please enter all information below");
           return;
           
       }
       patient p = new patient(name,id,contact);
       
       File file = new File ("patient.txt");
       if(!file.exists()) file.createNewFile();
       FileWriter fw = new FileWriter(file,true);
       fw.write(name+"#"+id+"#"+contact+"\n");
       fw.close();
       
       
       nameFiled.clear();
       idFiled.clear();
       contactField.clear();
       list.add(p);
    
    
    }

    @FXML
    private void resetOnAction(ActionEvent event) {
        nameFiled.clear();
       idFiled.clear();
       contactField.clear();
    }
    
}
