
/**
 * Represent an academic module at University of Limerick.
 * @author Enzo DORIGO/Antoine DOUINE
 */

package Academic;


public class Module {

    private String code;
    private String name;
    private int credits;
    private int semester; 
    private String teacherId;

    /**
     * Constructor of the class with the given code, name, credits,  semester and the faculty ID.
     * @param code The unique code of the module.
     * @param name The display name of the module.
     * @param credits The number of ECTS credits given by the module.
     * @param semester The semester in which the module is studied.
     * @param teacherId The teacher's ID 
     */
    public Module( String code,String name,int credits,int semester,String teacherId){
        this.code = code;
        this.name = name;
        this.credits = credits;
        this.semester = semester;
        this.teacherId = teacherId;
    }

    /**
     * Returns the module code.
     * @return code
     */
    public String getCode(){
        return code;
    }

    /**
    * Returns the module name.
    * @return name 
    */
    public String getName(){
        return name;
    }

    /**
     * Returns the teacher's ID
     * @return teacherId
     */

    public String getTeacherId(){
        return teacherId;
    }

    /**
     * Returns the number of credits ETCS.
     * @return credits
     */
    public int getCredits(){
        return credits;
    }

    /**
     * Returns the semester in which the module is studied.
     * @return semester
     */
    public int getSemester(){
        return semester;
    }

}
