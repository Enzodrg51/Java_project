package Academic;

/**
 * A department of the University
 */
public class Department {
    /** The unique code of the department */
    private String code;
    /** The name of the department */
    private String name;
    /**
     * The ID used by the department to acces its menu
     */
    private int ID;

    /**
     * Creates a department
     * @param ID the department's ID
     * @param code the code of the department
     * @param name the name of the department
     */
    public Department(int ID,String code, String name) {
        this.ID = ID;    
        this.code = code;
        this.name = name;
    }

    /**
     * @return the code of the department
     */
    public String getCode() {
        return code;
    }

    /**
     * @return the name of the department
     */
    public String getName() {
        return name;
    }

    /**
     * @return the ID of the department
     */
    public int getID() {
        return ID;
    }
}
