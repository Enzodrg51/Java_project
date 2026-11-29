package Storage;

import Academic.Module;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Access to modules.csv: code,name,credits,semester,facultyIds
 * @author Enzo DORIGO/Antoine DOUINE
 */
public class ModuleRepository extends CsvRepository<Module>{

    /**
     * The parent constructor creates the file.
     * @param filePath
     */
    public ModuleRepository(String filePath) {
        super(filePath);
    }

    /**
     * Returns the header line of programmes.csv.
     * @return the CSV header line
     */
    @Override
    protected String header() {
        return "code,name,credits,semester,teacherId";
    }

    /**
     * Converts a Module into one CSV line.
     * @param m a module
     * @return the Module built from the fields
     */
    @Override
    protected String format(Module m) {
        return String.join(Separator,m.getCode(),m.getName(),String.valueOf(m.getCredits()),String.valueOf(m.getSemester())
        ,String.valueOf(m.getTeacherId()));
    }

    /**
     * Converts one CSV line into a Module.
     * @param fields the line split on ',' 
     * @return A new module
     */
    @Override
    protected Module parse(String[] fields) {
        String code = fields[0].trim();
        String name = fields[1].trim();
        int credits = Integer.parseInt(fields[2].trim());
        int semester = Integer.parseInt(fields[3].trim());
        int teacherId = Integer.parseInt(fields[4].trim());
        return new Module(code,name,credits,semester,teacherId);
    }

    /**
     * Looks up a module by code.
     * @param code the module code
     * @return m the module find by the code
     */
    public Module findByCode(String code) {
        for (Module m : findAll()) {
            if (m.getCode().equals(code)) 
                return m;    
        }
        return null;
    }

    /**
     * Checks if a module with this code already exist
     * @param code the module code
     * @return true if there is a module with this code
     */
    public boolean exists(String code) {
        return findByCode(code) != null;
    }

    /**
     * Looks up a module by teacher's ID.
     * @param teacherId the teacher' ID
     * @return found the list of module where the teacher is.
     */
    public List<Module> findByTeacherId(int teacherId) {
        List<Module> found = new ArrayList<>();
        for (Module m : findAll()) {
            if (m.getTeacherId()== teacherId) {
                found.add(m);
            }
        }
        return found;
    }

    /**
     * Builds a map of all modules, indexed by module code.
     * Used by the QCA calculations to find the credits of a module from its code.
     * @return map an dictionary for different module
     */
    public Map<String, Module> asMap() {
        Map<String, Module> map = new HashMap<>();
        for (Module m : findAll()) {
            map.put(m.getCode(), m);
        }
        return map;
    }
}


    
