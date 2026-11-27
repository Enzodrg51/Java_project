package Storage;

import Academic.Student;
import java.util.List;

/**
 * Stores the student of the university in a CSV file.
 * format of the CSV file: id, name, programmeCode, currentYear
 * @author Enzo DORIGO/Antoine DOUINE
 */
public class StudentRepository extends CsvRepository<Student> {
    
    /**
     * Creates a repository for the student CSV file
     * @param filePath path of the CSV file
     */
    public StudentRepository(String filePath) {
        super(filePath);
    }

    /**
     * Finds a student by their ID
     * @param ID the ID of the student
     * @return the student with this ID or null
     */
    public Student findByID(int ID) {
        for (Student s : findAll()) {
            if (s.getID() == ID) {
                return s;
            }
        }
        return null;
    }

    /**
     * Checks if a student with this ID already exist
     * @param ID the student ID
     * @return true if there is a student with this ID
     */
    public boolean exists(int ID) {
        return findByID(ID) != null;
    }

    /**
     * Replaces the stored data of a student
     * @param updated the student with the new data
     * @return true if the student was found and updated
     */
    public boolean update(Student updated) {
        List<Student> all = findAll();
        for (int i = 0; i < all.size(); i++) {
            if (all.get(i).getID() == updated.getID()) {
                all.set(i, updated);
                saveAll(all);
                return true;
            }
        }
        return false;
    }

    /**
     * The format of the header
     */
    @Override
    protected String header() {
        return "id,name,programmeCode,currentYear";
    }

    /**
     * Builds a student from fields of one line of the CSV file
     * @param fields the value of one CSV line: id,name,programmeCode,currentYear
     * @return the student described by the line
     * @throws NumberFormatException if the ID or the year is not a valid number
     * @throws ArrayIndexOutOfBoundsException if the line has fewer than four fields
     */
    @Override
    protected Student parse(String[] fields) {
        int ID = Integer.parseInt(fields[0].trim());
        String name = fields[1].trim();
        String programmeCode = fields[2].trim();
        int currentYear = Integer.parseInt(fields[3].trim());
        return new Student(name, ID, programmeCode, currentYear);
    }

    /**
     * Converts a student into one line of the CSV file
     * @param s the student to convert
     * @return the CSV line
     */
    @Override
    protected String format(Student s) {
        String programmeCode = s.getProgrammeCode();
        if (programmeCode == null) {
            programmeCode = "";
        }
        return s.getID() + "," + s.getName() + "," + programmeCode + "," + s.getYear();
    }
}
