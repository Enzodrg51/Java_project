package Academic;

public class Teacher extends User {
    private String departmentCode;    

    public Teacher(int ID,String name, String departmentCode){
        super(name,ID);
        this.departmentCode = departmentCode;
    }

    public String getDepartmentCode(){
        return departmentCode;
    }
}