package Academic;

public class Student extends User{
    private String programmeCode;
    private int currentYear;

    public Student(String name, int ID, String programmeCode, int currentYear) {
        super(name, ID);
        this.programmeCode = programmeCode;
        this.currentYear = currentYear;
    }

    public String getProgrammeCode() {
        return programmeCode;
    }

    public void setProgrammeCode(String programmeCode) {
        this.programmeCode = programmeCode;
    }

    public int getYear() {
        return currentYear;
    }

    public void setYear(int currentYear) {
        this.currentYear = currentYear;
    }

    public boolean isRegistered() {
        if (programmeCode != null) {
            return true;
        }
        return false;
    }
}
