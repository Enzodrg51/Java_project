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
     * Creates a department
     * @param code the code of the department
     * @param name the name of the department
     */
    public Department(String code, String name) {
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
}
