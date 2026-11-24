package Academic;

public class Teacher extends User {
    private String departmentCode;    

    public Teacher(String name, int ID, String departmentCode){
        super(name,ID);
        this.departmentCode = departmentCode;
    }

    public String getDepartmentCode(){
        return departmentCode;
    }
}