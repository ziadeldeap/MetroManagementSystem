
package models;


public class Admin extends User{


    public Admin(String adminId, String adminName, String adminUsername, String adminPassword) {
        super(adminId, adminName, adminUsername, adminPassword, "ADMIN");
    }

}



