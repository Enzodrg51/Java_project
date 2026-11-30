package Menu;

import Academic.Student;
import Services.RecordsService;

/**
 * Menu of a student
 * @author Enzo DORIGO/Antoine DOUINE
 */
public class StudentMenu {
    /** Service used to read the student's data */
    private final RecordsService service;
    /** Reads the user's input */
    private final InputMenu input;

    /**
     * Creates the student menu
     * @param service the record service
     * @param input the input reader shared by all the menus
     */
    public StudentMenu(RecordsService service, InputMenu input) {
        this.service = service;
        this.input = input;
    }

    /**
     * Asks for the student's ID to show the menu
     */
    public void show() {
        int ID = input.readInt("Your student ID: ", 10000000, 99999999);
        Student s;
        try {
            s = service.getStudent(ID);
        }
        catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }
        System.out.println("Welcome " + s.getName() + ".");

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("=== Student menu ===");
            System.out.println("1 : View my transcript");
            System.out.println("0 : Back");
            int choice = input.readInt("Choice: ", 0, 1);

            if (choice == 1) {
                viewTranscript(ID);
            }
            else {
                running = false;
            }
        }
    }

    /**
     * Displays the transcript of the student
     * @param ID the student ID
     */
    private void viewTranscript(int ID) {
        try {
            System.out.println(service.getTranscript(ID));
        }
        catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
