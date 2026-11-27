package Academic;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import Regulations.ProgressionRule;
import Regulations.ProgressionStatus;

/**
 * A programme of study run by a department.
 * It contains a list of modules and uses a ProgressionRule to decide if a student progress or not.
 * @author Enzo DORIGO/Antoine DOUINE
 */
public class Programme {
    /** The unique code of the programme */
    private final String code;
    /** the name of the programme */
    private final String name;
    /** The duration of the programme in year */
    private final int durationYears;
    /** the code of the department running the programme */
    private final String departmentCode;
    /** The codes of the modules of the programme */
    private final ArrayList<String> moduleCodes;
    /** ProgressionRule applied to the student of the programme */
    private final ProgressionRule rule;

    /**
     * Creates an empty programme
     * @param code the code of the programme
     * @param name the name of the programme
     * @param durationYears the duration of the programme in year
     * @param departmentCode the code of the department running the programme
     * @param rule the ProgressionRule of the programme
     */
    public Programme(String code, String name, int durationYears, String departmentCode, ProgressionRule rule) {
        this.code = code;
        this.name = name;
        this.durationYears = durationYears;
        this.departmentCode = departmentCode;
        this.rule = rule;
        this.moduleCodes = new ArrayList<>();
    }

    /**
     * @return the code of the programme
     */
    public String getCode() {
        return code;
    }

    /**
     * @return the name of the programme
     */
    public String getName() {
        return name;
    }

    /**
     * @return the duration of the programme in year
     */
    public int getDurationYears() {
        return durationYears;
    }

    /**
     * @return the code of the department running the programme
     */
    public String getDepartmentCode() {
        return departmentCode;
    }

    /**
     * Adds module to the programme
     * @param moduleCode the code of the module
     */
    public void addModule(String moduleCode) {
        if (moduleCodes.contains(moduleCode)) {
            return;
        }   
        moduleCodes.add(moduleCode);
    }

    /**
     * @return the list of the module codes of the programme
     */
    public List<String> getModuleCodes() {
        return Collections.unmodifiableList(moduleCodes);
    }

    /**
     * @return the ProgressionRule of the programme
     */
    public ProgressionRule getRule() {
        return rule;
    }

    /**
     * Decides if a student of this programme progress or not
     * @param cumulativeQca the cumulative QCA of the student
     * @param failedModules the number of modules failed
     * @return the ProgressionStatus of the student
     */
    public ProgressionStatus evaluate(double cumulativeQca, int failedModules) {
        return rule.evaluate(cumulativeQca, failedModules);
    }

    /**
     * @return the programme information like "code - name (durationYears years)"
     */
    @Override
    public String toString() {
        return code + " - " + name + " (" + durationYears + " years)";
    }
}
