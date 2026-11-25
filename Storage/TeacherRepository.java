/**
 * This class only provides what is specific to teachers: the CSV header, the line-to-object conversion and the lookup by id.
 * @author Enzo DORIGO/Antoine DOUINE
 */
package Storage;

import Academic.Student;
import Academic.Teacher;

public class TeacherRepository extends CsvRepository<Teacher> {

    /**
     * The parent constructor creates the file.
     * @param filePath
     */
    public TeacherRepository(String filePath){
        super(filePath);
    }


    /**
     * Returns the header line of teacher.csv 
     * The order of the columns must match parse() and format().
     * Must return a constant: CsvRepository calls it in its constructor, before this subclass is fully initialised
     * @return the CSV header line
     */
    @Override
    protected String header(){
        return "Id,Name,Department code";
    }
    
    /**
     * Converts a Teacher into one CSV line. Called by add() and saveAll().
     * The column order must match header() and parse().
     * @param teacher
     * @return the CSV line, e.g. "12,Dr Murphy,CS"
     */
    @Override
    protected String format(Teacher teacher){
        return teacher.getID() + Separator + teacher.getName() + Separator + teacher.getDepartmentCode();
    }
    
    /**
     * Converts one CSV line into a Teacher. Called by findAll().
     * @param fields the line already split on the separator fields[0] = id, fields[1] = name, fields[2] = departmentCode
     * @return the Teacher built from the fields
     * @throws NumberFormatException if fields[0] is not a valid integer
     */
    @Override
    protected Teacher parse(String[] fields){
        int ID = Integer.parseInt(fields[0].trim());
        String name = fields[1].trim();
        String departmentCode = fields[2].trim();
        return new Teacher(ID,name,departmentCode);
    }

    /**
     * Looks up a teacher by id.
     * @param id the id to search for
     * @return the matching Teacher, or null if no teacher has this id
     */
    public Teacher findById(int id){
        for (Teacher t : findAll()) {
            if (t.getID() == id) {
                return t;
            }
        }
        return null;
    }

    /**
     * Checks if a teacher with this ID already exist
     * @param id the teacher ID
     * @return true if there is a teacher with this ID
     */
    public boolean exists(int id) {
        return findById(id) != null;
    }
}
