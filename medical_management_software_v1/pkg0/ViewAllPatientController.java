/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package medical_management_software_v1.pkg0;
import medical_management_software_v1.pkg0.patient;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Scanner;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author CYB3R_W0LF
 */
public class ViewAllPatientController implements Initializable {

    @FXML
    private TableView<patient> tableView;
    @FXML
    private TableColumn<patient, String> idField;
    @FXML
    private TableColumn<patient, String> nameField;
    @FXML
    private TableColumn<patient, String> contactField;
    @FXML
    private TextField reportField;
    @FXML
    private TableColumn<?, ?> reprtPatient;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            idField.setCellValueFactory(new PropertyValueFactory<patient, String>("id"));
            nameField.setCellValueFactory(new PropertyValueFactory<patient, String>("name"));
            contactField.setCellValueFactory(new PropertyValueFactory<patient, String>("contact"));
            tableView.setItems(AddPatientController.list);
            tableView.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
            AddPatientController.list.clear();
            File file = new File("patient.txt");
            Scanner sc;
            sc = new Scanner(file);
            if (!file.exists()) {
                file.createNewFile();
            }
            while (sc.hasNext()) {
                String a = "";
                a += sc.nextLine();
                String pa[] = a.split("#");
                patient p = new patient(pa[0], pa[1], pa[2]);
                AddPatientController.list.add(p);

            }

        } catch (FileNotFoundException ex) {
            System.getLogger(ViewAllPatientController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (IOException ex) {
            System.getLogger(ViewAllPatientController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

    }

    @FXML
    private void deleteOnAction(ActionEvent event) throws IOException {

        patient p = tableView.getSelectionModel().getSelectedItem();
        AddPatientController.list.remove(p);
        File file = new File("patient.txt");
        if (!file.exists()) {
            file.createNewFile();
        }
        FileWriter fw = new FileWriter(file);
        String s = "";
        for (patient a : AddPatientController.list) {
            s += a.getName() + "#" + a.getId() + "#" + a.getContact() + "\n";

        }
        fw.write(s);
        fw.close();

    }

    @FXML
private void addReportOnAction(ActionEvent event) {
    patient p = tableView.getSelectionModel().getSelectedItem();
    if (p == null) return;

    String s = reportField.getText();
    if (s == null || s.isEmpty()) return;

    p.addReport(s);  
    reportField.clear(); 
}

   

}
