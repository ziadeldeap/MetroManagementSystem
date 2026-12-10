
package models;

public class Staff extends User {

    public Staff(String staffId, String staffName, String staffUsername, String staffPassword) {
        super(staffId, staffName, staffUsername, staffPassword, "STAFF");
    }

}