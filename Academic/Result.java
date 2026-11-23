package Academic;

public class Result {

    private String studentId;
    private String moduleCode;
    private String academicYear;
    private int semester;
    private Grade grade;

    public Result(String studentId, String moduleCode, String academicYear, int semester, Grade grade){
        this.studentId = studentId;
        this.moduleCode = moduleCode;
        this.academicYear = academicYear;
        this.semester = semester;
        this.grade = grade;
    }
    
        public String getStudentId(){
        return studentId;
    }

    public String getModulecode(){
        return moduleCode;
    }

    public String getAcademicYear(){
        return academicYear;
    }

    public Grade getGrade(){
        return grade;
    }

    public int getSemester(){
        return semester;
    }

    public void setGrade(Grade grade){
        this.grade = grade;
    }

    public boolean isPass(){
        return grade.isPass();
    }

}
