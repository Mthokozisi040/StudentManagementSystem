/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ump.scms.dict312.studentmanagementsystem;

/**
 *
 * @author mbuya
 */

/**
 *A simple data class representing a Student object
 * In later sections, this class will become a JPA Entity
 * 
 */
public class Student {
    private Long id;
    private String firstname;
    private String lastname;
    private String emailAddress;
    
    public Student(){
        
    }

    Student(long id, String firstname, String lastname, String emailAddress) {
        // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        this.id = id;
        this.firstname =firstname;
        this.lastname = lastname;
        this.emailAddress = emailAddress;
    }
    
    //Getter and Setter

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    @Override
    public String toString() {
        return "Student{" + "id=" + id + ", firstname=" + firstname 
                + ", lastname=" + lastname + ", emailAddress=" 
                + emailAddress + '}';
    }
    
    
    
}
