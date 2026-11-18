import java.util.ArrayList;

public class Programme {
    private String code;
    private String name;
    private int durationYears;
    private String departmentCode;
    private ArrayList<String> moduleCodes = new ArrayList<String>();
    //private type type;

    public Programme(String code, String name, int durationYears, String departmentCode) {
        this.code = code;
        this.name = name;
        this.durationYears = durationYears;
        this.departmentCode = departmentCode;
        //this.type = type;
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

    public void addModuleCode(String moduleCode) {
        if (moduleCodes.contains(moduleCode)) {
            System.out.println("Already in the module list.");
            return;
        }   
        moduleCodes.add(moduleCode);
        System.out.println("Done.");
    }

    public ArrayList<String> getModuleCodes() {
        return moduleCodes;
    }

    //gettype and other maybe
}
