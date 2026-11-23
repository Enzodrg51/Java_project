package Academic;

public class Module {

    private String code;
    private String name;
    private int credits;
    private int semester; 
    private String facId;

    public Module( String code,String name,int credits,int semester,String facId){
        this.code = code;
        this.name = name;
        this.credits = credits;
        this.semester = semester;
        this.facId = facId;
    }

    public String getCode(){
        return code;
    }

    public String getName(){
        return name;
    }

    public String getfacId(){
        return facId;
    }

    public int getCredits(){
        return credits;
    }

    public int getSemester(){
        return semester;
    }

}
