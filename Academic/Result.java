package Academic;

/**
 * Represent the academic result obtained by a student in a given module for specific years and semester.
 * @author Enzo DORIGO/Antoine DOUINE
 */
public class Result {

    private int ID;
    private String moduleCode;
    private String academicYear;
    private int semester;
    private Grade grade;

    /** 
     * Constructor of the result class with the student ID, module code, year, semester and the grade.
     * @param ID The student ID.
     * @param moduleCode The module code.
     * @param academicYear The academic year in wich the student is.
     * @param semester The semester in wich the student is.
     * @param grade The grade given for the module.
     */
    public Result(int ID, String moduleCode, String academicYear, int semester, Grade grade){
        this.ID = ID;
        this.moduleCode = moduleCode;
        this.academicYear = academicYear;
        this.semester = semester;
        this.grade = grade;
    }
    
    /**
    * @return ID the student ID.
    */
    public int getStudentId(){
        return ID;
    }

    /**
    * @return moduleCode the module code
    */
    public String getModulecode(){
        return moduleCode;
    }

    /**
    * @return academicYear the academic year
    */
    public String getAcademicYear(){
        return academicYear;
    }

    /**
    * @return grade the grade
    */
    public Grade getGrade(){
        return grade;
    }

    /**
    * @return semester the semester in wich the student is
    */
    public int getSemester(){
        return semester;
    }

    /** 
     * Update grade.
     * @param grade
     */
    public void setGrade(Grade grade){
        this.grade = grade;
    }

    /**
    * @return true or false depending on wheter the student passes or not
    */  
    public boolean isPass(){
        return grade.isPass();
    }
}
