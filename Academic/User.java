package Academic;

/**
 * Parent class for every person using the system.
 * It stores the informations common to all users.
 * @author Enzo DORIGO/Antoine DOUINE
 */
public class User{
    /** The name of the user */
    private String name;

    /** The unique ID number of the user */
    private int ID;

    /**
     * Creates a user
     * @param name the name of the user
     * @param ID the ID of the user
     */
    public User(String name, int ID) {
        this.name = name;
        this.ID = ID;
    }

    /**
     * @return the name of the user
     */
    public String getName() {
        return name;
    }

    /**
     * @return the ID of the user
     */
    public int getID() {
        return ID;
    }

    /**
     * @return the user informations in this format: "id - name"
     */
    public String toString() {
        return ID + " - " + name;
    }
}