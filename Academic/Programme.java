package Academic;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import Regulations.ProgressionRule;
import Regulations.ProgressionStatus;

public class Programme {
    private final String code;
    private final String name;
    private final int durationYears;
    private final String departmentCode;
    private final ArrayList<String> moduleCodes;
    private final ProgressionRule rule;

    public Programme(String code, String name, int durationYears, String departmentCode, ProgressionRule rule) {
        this.code = code;
        this.name = name;
        this.durationYears = durationYears;
        this.departmentCode = departmentCode;
        this.rule = rule;
        this.moduleCodes = new ArrayList<>();
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getDurationYears() {
        return durationYears;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    public void addModule(String moduleCode) {
        if (moduleCodes.contains(moduleCode)) {
            System.out.println("Already in the module list.");
            return;
        }   
        moduleCodes.add(moduleCode);
        System.out.println("Done.");
    }

    public List<String> getModuleCodes() {
        return Collections.unmodifiableList(moduleCodes);
    }

    public ProgressionRule getRule() {
        return rule;
    }

    public ProgressionStatus evaluate(double qca, int failedModules) {
        return rule.evaluate(qca, failedModules);
    }

    @Override
    public String toString() {
        return code + " - " + name + " (" + durationYears + " years)";
    }
}
