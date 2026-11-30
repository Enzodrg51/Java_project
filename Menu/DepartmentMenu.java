package Menu;

import Services.RecordsService;
import Academic.Department;

/**
 * Menu of department
 * @author Enzo DORIGO/Antoine DOUINE
 */
public class DepartmentMenu {
    /** Service used to read and record the data */
    private final RecordsService service;
    /** RReads the user's input */
    private final InputMenu input;

    /**
     * Creates the department's menu
     * @param service the record service
     * @param input the input reader shared by all the menus
     */
    public DepartmentMenu(RecordsService service, InputMenu input) {
        this.service = service;
        this.input = input;
    }

    /**
     * Displays the department menu
     */
    public void show() {
        int ID = input.readInt("Department ID: ",1000,9999);
        Department d;
        try {
            d = service.getDepartment(ID);
        }
        catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }
        System.out.println("Department: " + d.getName());

        boolean running = true;
        while (running == true) {
            System.out.println();
            System.out.println("=== Department Menu ===");
            System.out.println("1 : Add a student");
            System.out.println("2 : Add a programme");
            System.out.println("3 : Add a module");
            System.out.println("4 : Register a student on a programme");
            System.out.println("5 : Hold an exam board");
            System.out.println("0 : Back");
            int choice = input.readInt("Choice: ", 0, 5);

            try {
                if (choice == 1) {
                    addStudent();
                }
                else if (choice == 2) {
                    addProgramme(d.getCode());
                }
                else if (choice == 3) {
                    addModule();
                }
                else if (choice == 4) {
                    registerStudent();
                }
                else if (choice == 5) {
                    holdExamBoard(d.getCode());
                }
                else {
                    running = false;
                }
            }
            catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    /**
     * Asks for the ID and name of a new student and adds th student
     */
    private void addStudent() {
        int ID = input.readInt("Student ID: ", 10000000, 99999999);
        String name = input.readLine("Full name: ");
        service.addStudent(ID, name);
        System.out.println("Student added");
    }

    /**
     * Asks for the data of a new programme and adds the programme
     * @param departmentCode
     */
    private void addProgramme(String departmentCode) {
        String code = input.readLine("Programme code: ");
        String name = input.readLine("Programme name: ");
        int years = input.readInt("Duration in years: ", 1, 6);
        String level = input.readLine("Level (UG or PG): ");
        service.addProgramme(code, name, years, departmentCode, level);
        System.out.println("Programme added");
    }

    /**
     * Asks for the data of a new module and adds it to a programme
     */
    private void addModule() {
        String code = input.readLine("Module code: ");
        String name = input.readLine("Module name: ");
        int credits = input.readInt("Credits: ", 1, 60);
        int semester = input.readInt("Semester (1 or 2): ", 1, 2);
        int teacherID = input.readInt("ID of the responsible teacher: ", 10000000, 99999999);
        String programmeCode = input.readLine("Programme code: ");
        service.addModule(code, name, credits, semester, teacherID, programmeCode);
        System.out.println("Module added");
    }

    /**
     * Asks for a student ID and a programme code and register the student on that programme
     */
    private void registerStudent() {
        int studentID = input.readInt("Student ID: ", 10000000, 99999999);
        String programmeCode = input.readLine("Programme code: ");
        service.registerStudent(studentID, programmeCode);
        System.out.println("Student registered");
    }

    /**
     * Asks for the academic year and semester, then displays the exam board report of the department
     * @param departmentCode
     */
    private void holdExamBoard(String departmentCode) {
        String year = input.readAcademicYear("Academic year (e.g. 2026/27): ");
        int semester = input.readInt("Semester (1 or 2): ", 1, 2);
        System.out.println(service.holdExamBoard(departmentCode, year, semester));
    }
}
