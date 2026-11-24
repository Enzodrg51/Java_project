/**
 * Represent the academic result obtained by a student in a given module for specific years and semester.
 * @author Enzo DORIGO/Antoine DOUINE
 */

package Academic;


public class Result {

    private String studentId;
    private String moduleCode;
    private String academicYear;
    private int semester;
    private Grade grade;

    /** 
     * Constructor of the result class with the student ID, module code, year, semester and the grade.
     * @param studentId The student ID.
     * @param moduleCode The module code.
     * @param academicYear The academic year in wich the student is.
     * @param semester The semester in wich the student is.
     * @param grade The grade given for the module.
     */
    public Result(String studentId, String moduleCode, String academicYear, int semester, Grade grade){
        this.studentId = studentId;
        this.moduleCode = moduleCode;
        this.academicYear = academicYear;
        this.semester = semester;
        this.grade = grade;
    }
    
    /**
    * Returns the student ID.
    * @return studentId 
    */
    public String getStudentId(){
        return studentId;
    }

    /**
    * Returns the module code.
    * @return moduleCode 
    */
    public String getModulecode(){
        return moduleCode;
    }

    /**
    * Returns the academic year.
    * @return academicYear 
    */
    public String getAcademicYear(){
        return academicYear;
    }

    /**
    * Returns the grade.
    * @return grade 
    */
    public Grade getGrade(){
        return grade;
    }

    /**
    * Returns the semester in wich the student is.
    * @return semester 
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
    * Returns boolean depending on whether the student passes or not
    * @return true or false 
    */  
    public boolean isPass(){
        return grade.isPass();
    }
}
