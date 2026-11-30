package Menu;

import Services.RecordsService;

/**
 * Entry point of the UL Student Record System.
 * @author Enzo DORIGO/Antoine DOUINE
 */
public class Main {

    /**
     * Starts the application
     */
    public static void main(String[] args) {
        RecordsService service = new RecordsService("data");
        InputMenu input = new InputMenu();
        StudentMenu studentMenu = new StudentMenu(service, input);
        TeacherMenu teacherMenu = new TeacherMenu(service, input);
        DepartmentMenu departmentMenu = new DepartmentMenu(service, input);

        System.out.println("=== UL Student Records System ===");
        boolean running = true;
        while (running == true) {
            System.out.println();
            System.out.println("1 : Student");
            System.out.println("2 : Teacher");
            System.out.println("3 : Department");
            System.out.println("0 : Quit");
            int choice = input.readInt("Choose your role: ", 0, 3);

            if (choice == 1) {
                studentMenu.show();
            }
            else if (choice == 2) {
                teacherMenu.show();
            }
            else if (choice == 3) {
                departmentMenu.show();
            }
            else {
                running = false;
            }
        }
        System.out.println("Goodbye");
    }
}
