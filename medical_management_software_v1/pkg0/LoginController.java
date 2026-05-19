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
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author CYB3R_W0LF
 */
public class LoginController implements Initializable {

    @FXML
    private TextField usernameField;
    @FXML
    private TextField passwordField;
    @FXML
    private Label label;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void loginOnAction(ActionEvent event) throws IOException {
    
    String username,password;
    
    username=usernameField.getText();
    password=passwordField.getText();
    if (username==""||password=="")
    {   
        label.setText("Wrong Username or Password");
        return ;
        
    }
    else if(username.equals("admin") && password.equals("admin"))
    {
        Pane pane = FXMLLoader.load(getClass().getResource("homepage.fxml"));
        Scene scene = new Scene(pane);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setResizable(true); 
        Medical_ManageMent_Software_v10.stage.close();
        stage.show();
    }
    else{
        label.setText("Wrong UserName or PassWord");
    }
   
    
    }
    
}
