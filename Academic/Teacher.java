public class Teacher extends User {

    private String module;
    private String department;    

    public Teacher(String name, int ID,String module , String department){
        super(name,ID);
        this.module = module;
        this.department = department;
    }

    public String getMod(){
        return module;
    }

    public String getDep(){
        return department; 
    }
}