package Storage;

import Academic.Programme;
import Regulations.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Only the CSV header, the line/object conversion and the lookups live here.
 * @author Enzo DORIGO/Antoine DOUINE
 */
public class ProgrammeRepository extends CsvRepository<Programme> {

    private static final String MODULE_SEP = ";";

    /**
     * The parent constructor creates the file.
     * @param filePath
     */
    public ProgrammeRepository(String filePath) {
        super(filePath);
    }

    /**
     * Looks up a programme by code.
     * @param code
     * @return p
     */
    public Programme findByCode(String code) {
        for (Programme p : findAll()) {
            if (p.getCode().equals(code)) 
                return p;    
        }
        return null;
    }

    /**
     * Checks if a programme with this code already exist
     * @param code the programme code
     * @return true if there is a programme with this code
     */
    public boolean exists(String code) {
        return findByCode(code) != null;
    }

    /**
     * Looks up a programme by departement code.
     * @param deptCode 
     * @return found
     */
    public List<Programme> findByDepartment(String deptCode) {
        List<Programme> found = new ArrayList<>();
        for (Programme p : findAll()) {
            if (p.getDepartmentCode().equals(deptCode)) {
                found.add(p);
            }
        }
        return found;
    }

    /**
     * Replaces in programme.csv the line of an existing program with its modified version.
     * @param programme 
     * @throws IllegalArgumentException if the code is not in the file
     */
    public void update(Programme programme) {
        List<Programme> all = findAll();
        for (int i = 0; i < all.size(); i++) {
            if (all.get(i).getCode().equals(programme.getCode())) {
                all.set(i, programme);
                saveAll(all);
                return;
            }
        }
        throw new IllegalArgumentException("Unknown programme: " + programme.getCode());
    }

    /**
     * Returns the header line of programmes.csv.
     * @return the CSV header line
     */
    @Override
    protected String header() {
        return "code,name,durationYears,departmentCode,level,moduleCodes";
    }

    /**
     * Converts a Programme into one CSV line.
     * @param p a programme
     * @return the Programme built from the fields
     */
    @Override
    protected String format(Programme p) {
        return String.join(Separator,p.getCode(),p.getName(),String.valueOf(p.getDurationYears()),
        p.getDepartmentCode(),p.getRule().getLevelCode(),String.join(MODULE_SEP, p.getModuleCodes()));
    }

    /**
     * Converts one CSV line into a Programme.
     * @param fields the line split on ',' ; fields[5] (moduleCodes) may be empty or missing
     * @return programme 
     * @throws NumberFormatException if durationYears is not an integer
     */
    @Override
    protected Programme parse(String[] fields) {
        Programme programme = new Programme(fields[0].trim(),fields[1].trim(),
        Integer.parseInt(fields[2].trim()),fields[3].trim(),createRule(fields[4].trim()));
        if (fields.length > 5 && !fields[5].trim().isEmpty()) {
            for (String moduleCode : fields[5].split(MODULE_SEP)) {
                if (!moduleCode.trim().isEmpty()) {
                    programme.addModule(moduleCode.trim());
                }
            }
        }
        return programme;
    }
    /**
    * Builds the progression rule matching the level written in programme.csv.
    * @param level the level column of the CSV line: "UG" or "PG"
    * @return the matching ProgressionRule
    * @throws IllegalArgumentException if level is neither "UG" nor "PG"
    */
    private ProgressionRule createRule(String level) {
        if (level.equals("UG")) {
            return new Undergraduate();
        }
        if (level.equals("PG")) {
            return new Postgraduate();
        }
        throw new IllegalArgumentException("Unknown level: " + level);
    }
}

