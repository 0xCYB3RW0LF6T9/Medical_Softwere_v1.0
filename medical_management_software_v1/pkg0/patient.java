/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medical_management_software_v1.pkg0;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 *
 * @author CYB3R_W0LF
 */
public class patient {
    private ObservableList<String> reports = FXCollections.observableArrayList();
    String name,id,contact,date,report;

    public void setReport(String report) {
        this.report = report;
    }

    public String getReport() {
        return report;
    }
    public void addReport(String report) {
        reports.add(report);
    }

    public ObservableList<String> getReports() {
        return reports;
    }

    public patient(String name, String id, String contact) {
        this.name = name;
        this.id = id;
        this.contact = contact;
        
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getContact() {
        return contact;
    }

    public String getDate() {
        return date;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public void setDate(String date) {
        this.date = date;
    }
    
}
