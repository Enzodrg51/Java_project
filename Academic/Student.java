package Academic;

/**
 * A student of the university.
 * @author Enzo DORIGO/Antoine DOUINE
 */
public class Student extends User{
    /** Code of the programm the student is registered on */
    private String programmeCode;
    /** Current year of study */
    private int currentYear;

    /**
     * Creates a student
     * @param name the name of the student
     * @param ID the id of the student
     * @param programmeCode the code of the programme of an empty string if not registered
     * @param currentYear the current year of study
     */
    public Student(String name, int ID, String programmeCode, int currentYear) {
        super(name, ID);
        if (programmeCode == null) {
            programmeCode = "";
        }
        this.programmeCode = programmeCode;
        this.currentYear = currentYear;
    }

    /**
     * @return the code of the programme of the student
     */
    public String getProgrammeCode() {
        return programmeCode;
    }

    /**
     * Registers the student to a programme
     * @param programmeCode the code of the programme
     */
    public void setProgrammeCode(String programmeCode) {
        if (programmeCode == null) {
            programmeCode = "";
        }
        this.programmeCode = programmeCode;
    }

    /**
     * @return the current year of study
     */
    public int getYear() {
        return currentYear;
    }

    /**
     * Changes the current year of study
     * @param currentYear the new year of study
     */
    public void setYear(int currentYear) {
        this.currentYear = currentYear;
    }

    /**
     * Checks if the student is registered on a programme
     * @return true if the programme code is set
     */
    public boolean isRegistered() {
        if (!programmeCode.isBlank()) {
            return true;
        }
        return false;
    }
}
