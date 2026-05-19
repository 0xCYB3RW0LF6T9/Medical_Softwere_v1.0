/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package medical_management_software_v1.pkg0;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Scanner;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * FXML Controller class
 *
 * @author CYB3R_W0LF
 */
public class ViewAllDoctorsController implements Initializable {

    @FXML
    private TableView<doctor> tableList;
    @FXML
    private TableColumn<doctor, String> nameCol;
    @FXML
    private TableColumn<doctor, String> idCol;
    @FXML
    private TableColumn<doctor, String> typeCol;
    @FXML
    private TableColumn<doctor, String> startCol;
    @FXML
    private TableColumn<doctor, String> endCol;
    @FXML
    private TableColumn<doctor, String> contactCol;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        nameCol.setCellValueFactory(new PropertyValueFactory<doctor,String>("name"));
        idCol.setCellValueFactory(new PropertyValueFactory<doctor,String>("id"));
        typeCol.setCellValueFactory(new PropertyValueFactory<doctor,String>("type"));
        startCol.setCellValueFactory(new PropertyValueFactory<doctor,String>("stime"));
        endCol.setCellValueFactory(new PropertyValueFactory<doctor,String>("etime"));
       contactCol.setCellValueFactory(new PropertyValueFactory<doctor,String>("econtact"));
        tableList.setItems(AddDoctorController.list);
         AddDoctorController.list.clear();
         tableList.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        
        File file = new File ("doctor.txt");
        Scanner sc = null;
        try {
            sc = new Scanner(file);
        } catch (FileNotFoundException ex) {
            System.getLogger(ViewAllDoctorsController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        if(!file.exists()) try {
            file.createNewFile();
        } catch (IOException ex) {
            System.getLogger(ViewAllDoctorsController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        String aa="";
        while(sc.hasNext())
        { aa+=sc.nextLine();
        String as[]=aa.split("#");
        doctor dc = new doctor(as[0],as[1],as[2],as[3],as[4],as[05]);
        AddDoctorController.list.add(dc);
            
        }
        
        
        
        
        
    }    

    @FXML
    private void removeOnAction(ActionEvent event) throws IOException {
        doctor dc = tableList.getSelectionModel().getSelectedItem();
         AddDoctorController.list.remove(dc);
         File file = new File("doctor.txt");
        if(!file.exists())  file.createNewFile();
        FileWriter fw = new FileWriter(file);
        String str="";
        for(doctor a :AddDoctorController.list )
        {
            str+=a.getName()+"#"+a.getId()+"#"+a.getType()+"#"+a.getStime()+"#"+a.getEtime()+"#"+a.getEcontact()+"\n";
        }
         fw.write(str); fw.close();
         
    }

    @FXML
    private void viewReportOnAction(ActionEvent event) {
    }
    
}
