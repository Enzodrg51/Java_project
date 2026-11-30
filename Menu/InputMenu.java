package Menu;
import Academic.Grade;
import java.util.Scanner;

/**
 * Reads and validates what the user types in the console.
 * @author Enzo DORIGO/Antoine DOUINE
 */
public class InputMenu{
    
    private Scanner scanner;

    public InputMenu(){
        this.scanner = new Scanner(System.in);
    }

    /**
     * Reads non-empty line of text
     * @param inp
     * @return line
     */
    public String readLine(String inp){
        while (true){
            System.out.println(inp);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()){
                return line;
            }
            System.out.println("Input cannot be empty.");
            System.out.println("Please enter some text");
        }
    }

    /**
     * Reads an integer between min and max
     * @param text
     * @param min
     * @param max
     * @return value the value of the integer input
     */
    public int readInt(String text , int min , int max){
        while (true){
            String inp = readLine(text);
            try {
                int value = Integer.parseInt(inp);
                if (value >= min && value <= max){
                    return value;
                } 
            System.out.println("Please enter a number between " + min + " and " + max);
        } catch (NumberFormatException e){
            System.out.println("Please enter a valid number");
            }
        }
    }

    /**
     * Reads a valid academic year (format: 2026/27)
     * @param text the academic year
     * @return the academic year typed by the user
     */
    public String readAcademicYear(String text) {
        while (true) {
            String line = readLine(text);
            if (line.matches("\\d{4}/\\d{2}")) {
                return line;
            }
            System.out.println("Please use the format 2026/27");
        }
    }

    /**
     * Reads a valid grade(A1,A2,....,F,NG)
     * @param grade
     * @return the matching grade
     */
    public Grade readGrade(String grade){
        while(true){
            String text = readLine(grade);
            try{
                return Grade.fromString(text);
            } catch (IllegalArgumentException e){
                System.out.println("Unknown grade.");
            }
        }
    }
}
