package Academic;

/**
 * Represent an academic module at University of Limerick.
 * @author Enzo DORIGO/Antoine DOUINE
 */
public class Module {

    private String code;
    private String name;
    private int credits;
    private int semester; 
    private int teacherId;

    /**
     * Constructor of the class with the given code, name, credits,  semester and the faculty ID.
     * @param code The unique code of the module.
     * @param name The display name of the module.
     * @param credits The number of ECTS credits given by the module.
     * @param semester The semester in which the module is studied.
     * @param teacherId The teacher's ID 
     */
    public Module( String code,String name,int credits,int semester,int teacherId){
        this.code = code;
        this.name = name;
        this.credits = credits;
        this.semester = semester;
        this.teacherId = teacherId;
    }

    /**
     * @return code
     */
    public String getCode(){
        return code;
    }

    /**
    * @return name the module name
    */
    public String getName(){
        return name;
    }

    /**
     * @return teacherId the teacher's ID
     */

    public int getTeacherId(){
        return teacherId;
    }

    /**
     * @return credits the number of credits ETCS
     */
    public int getCredits(){
        return credits;
    }

    /**
     * @return semester the semester in which the module is studied.
     */
    public int getSemester(){
        return semester;
    }

}
