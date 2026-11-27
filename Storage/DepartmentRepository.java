package Storage;

import Academic.Department;

/**
 * Stores the departments of the university in a CSV file
 * format: code,name
 * @author Enzo DORIGO/Antoine DOUINE
 */
public class DepartmentRepository extends CsvRepository<Department>{
    /**
     * Creates a repository for the departments CSV file
     * @param filePath the path of the CSV file
     */
    public DepartmentRepository(String filePath) {
        super(filePath);
    }

    /**
     * Finds a department by their code
     * @param code the code of the department
     * @return the department with this code or null
     */
    public Department findByCode(String code) {
        for (Department d : findAll()) {
            if (d.getCode().equalsIgnoreCase(code)) {
                return d;
            }
        }
        return null;
    }

    /**
     * Checks if a department with this code already exist
     * @param code the department code
     * @return true if there is a department with this ID
     */
    public boolean exists(String code) {
        return findByCode(code) != null;
    }

    /**
     * @return the format of the header
     */
    @Override
    protected String header() {
        return "id,code,name";
    }

    /**
     * Builds a department from fields of one line of the CSV file
     * @param fields the value of one CSV line: code,name
     * @return the department described by the line
     * @throws ArrayIndexOutOfBoundsException if the line has fewer than two fields
     */
    @Override
    protected Department parse(String[] fields) {
        int ID = Integer.parseInt(fields[0].trim());
        String code = fields[1].trim();
        String name = fields[2].trim();
        return new Department(ID,code, name);
    }

    /**
     * Converts a department into one line of the CSV file
     * @param d the department to convert
     * @return the CSV line
     */
    @Override
    protected String format(Department d) {
        return d.getID() + d.getCode() + "," + d.getName();
    }

    /**
     * Finds a department by their code
     * @param code the code of the department
     * @return the department with this code or null
     */
    public Department findByID(int ID) {
        for (Department d : findAll()) {
            if (d.getID()==ID) {
                return d;
            }
        }
        return null;
    }
}
