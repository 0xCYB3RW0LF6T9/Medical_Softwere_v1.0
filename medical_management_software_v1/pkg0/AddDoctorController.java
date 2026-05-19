/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package medical_management_software_v1.pkg0;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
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
public class AddDoctorController implements Initializable {

    @FXML
    private TextField nameField;
    @FXML
    private TextField idField;
    @FXML
    private TextField typeField;
    @FXML
    private TextField s_timeField;
    @FXML
    private TextField e_timeField;
    @FXML
    private TextField contactField;
    @FXML
    private Label disDoctor;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }

    static ObservableList<doctor> list = FXCollections.observableArrayList();
    @FXML
    private void submitOnAction(ActionEvent event) throws IOException {

        String name, id, type, stime, etime, contact;
        name = nameField.getText();
        id = idField.getText();
        type = typeField.getText();
        stime = s_timeField.getText();
        etime = e_timeField.getText();
        contact = contactField.getText();
        if(name.equals("")||id.equals("")||type.equals("")||stime.equals("")||etime.equals("")||contact.equals(""))
        {
            disDoctor.setText("Enter all information");
            return;
        }
        doctor dc = new doctor(name, id, type, stime, etime, contact);
        list.add(dc);
        File file = new File("doctor.txt");
        if (!file.exists()) {
            file.createNewFile();
        }
        FileWriter fw = new FileWriter(file, true);
        fw.write(name + "#" + id + "#" + type + "#" + stime + "#" + etime + "#" + contact + "\n");
        fw.close();

        nameField.clear();
        idField.clear();
        typeField.clear();
        s_timeField.clear();
        e_timeField.clear();
        contactField.clear();
    }

    @FXML
    private void resetOnAction(ActionEvent event) {
        nameField.clear();
        idField.clear();
        typeField.clear();
        s_timeField.clear();
        e_timeField.clear();
        contactField.clear();
    }

}
