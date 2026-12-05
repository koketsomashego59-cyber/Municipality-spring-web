/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Future CEO
 */

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "residents")

public class Data {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // MySQL AUTO_INCREMENT
    
    @Column(name = "request_id")
    private Integer requestId; //This will be for the auto incremet primary key 
    
     @Column(name = "citizen_first_name", length = 50)
    private String citizenFirstName;
     
    @Column(name = "citizen_last_name", length = 50)
    private String citizenLastName;
      
    @Column(name = "request_type", length = 50)
    private String requestType;
       
    @Column(name = "description", length = 750)
    private String description;
    
    @Column(name = "status", length = 20)
    private String status;

    public Data() {}
    public Data(Integer requestId, String citizenFirstName, String citizenLastName, String requestType, String description, String status) {
        this.requestId = requestId;
        this.citizenFirstName = citizenFirstName;
        this.citizenLastName = citizenLastName;
        this.requestType = requestType;
        this.description = description;
        this.status = status;
    }
    public Integer getRequestId(){
        return requestId;
    }
    public void setRequestId(Integer requestid){
        this.requestId = requestid;
    }
    public String getCitizenFirstName(){
        return citizenFirstName;
    }
    public void setCitizenFirstName(String citizenFirstName){
        this.citizenFirstName = citizenFirstName;
    }
    public String getCitizenLastName(){
        return citizenLastName;
    }
    public void setCitizenLastName(String citizenLastName){
        this.citizenLastName = citizenLastName;
    }
    public String getRequestType(){
        return requestType;
    }
    public void setRequestType(String requestType){
        this.requestType = requestType;
    }
    public String getDescription(){
        return description;
    }
    public void setDescription(String description){
        this.description = description;
    }
    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status = status;
    }  
}
