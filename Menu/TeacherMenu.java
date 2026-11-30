package Menu;

import Academic.Grade;
import Academic.Module;
import Academic.Teacher;
import Academic.Student;
import Services.RecordsService;
import java.util.List;

/**
 * Console menu for teacher.
 * @author Enzo DORIGO/Antoine DOUINE
 */
public class TeacherMenu {

    private final RecordsService service;
    private final InputMenu input;

    /**
     * Constructor class.
     * @param service
     * @param input
     */
    public TeacherMenu(RecordsService service , InputMenu input){
        this.service = service;
        this.input = input;
    }

    /**
     * Lets teacher choose one of this modules, then reads the grade
     * of each student registred on it
     * @param teacherID 
     */
    public void submitResults(int teacherID){
        List<Module> modules = service.getModuleTaughtBy(teacherID);
        if (modules.isEmpty()){
            System.out.println("You teach no module.");
            return;
        }
        System.out.println("Your modules: ");
        for (int i = 0; i < modules.size(); i++){
            Module m = modules.get(i);
            System.out.println((i+1) + " : " + m.getCode() + " - " + m.getName());
        }
        int index = input.readInt("Module number: ", 1, modules.size());
        Module chosen = modules.get(index-1);

        List<Student> students = service.getStudentInModule(chosen.getCode());
        if (students.isEmpty()){
            System.out.println("No student is registered on this module.");
            return;   
        }

        String year = input.readAcademicYear("Academic Year (e.g. 2026/27): ");
        for (Student s : students){
            Grade grade = input.readGrade("Grade for " + s + ": ");
            try {
                String modcode = String.valueOf(chosen.getCode());
                service.recordResult(teacherID, s.getID(), modcode,year, grade);
            } catch (IllegalArgumentException e){
                System.out.println("Error: " + e.getMessage());
            } 
        }
        System.out.println("Results submitted successfully");
    } 

    /**
     * Asks student ID and displays his transcript.
     */
    public void lookUpTranscript(){
        int ID = input.readInt("Enter student ID",10000000, 99999999 );
        try{
            System.out.println(service.getTranscript(ID));
        } catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Displays the teacher menu and handles the choices.
     */
    public void show(){
        int ID = input.readInt("Your teacher ID: ", 10000000, 99999999);
        Teacher t;
        try {
            t = service.getTeacher(ID);
        }
        catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }
        System.out.println("Welcome " + t.getName() + ".");

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("=== Teacher menu ===");
            System.out.println("1 : Submit results for a module");
            System.out.println("2 : Look up a student transcript");
            System.out.println("0 : Back");
            int choice = input.readInt("Choice", 0, 2);

            if (choice ==1){
                submitResults(ID);
            }
            else if (choice == 2){
                lookUpTranscript();
            }
            else {
                running = false;
            }
        }
    }
}
