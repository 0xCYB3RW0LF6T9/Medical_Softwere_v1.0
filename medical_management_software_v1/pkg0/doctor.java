/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medical_management_software_v1.pkg0;

/**
 *
 * @author CYB3R_W0LF
 */
public class doctor {
    String name,id,type,stime,etime,econtact;

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getStime() {
        return stime;
    }

    public String getEtime() {
        return etime;
    }

    public String getEcontact() {
        return econtact;
    }

    public doctor(String name, String id, String type, String stime, String etime, String econtact) {
        this.name = name;
        this.id = id;
        this.type = type;
        this.stime = stime;
        this.etime = etime;
        this.econtact = econtact;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    

    public void setName(String name) {
        this.name = name;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setStime(String stime) {
        this.stime = stime;
    }

    public void setEtime(String etime) {
        this.etime = etime;
    }

    public void setEcontact(String econtact) {
        this.econtact = econtact;
    }
    
    
    
    
}
