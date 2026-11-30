package Academic;

/**
 * Represents the grading scale of the University of Limerick.
 * @author Enzo DORIGO/Antoine DOUINE
 */
public enum Grade {

    /**
     * The different grades with their pass rates at the next level 
     */
    A1(4.00, true),
    A2(3.60, true),
    B1(3.20, true),
    B2(3.00, true),
    B3(2.80, true),
    C1(2.60, true),
    C2(2.40, true),
    C3(2.00, true),
    D1(1.60, true),
    F(0.00, false),
    NG(0.00, false);

    private final double points;
    private final boolean pass;

    /**
     * Constructor of the enum class with the point grade and its validation
     * @param points The point grade
     * @param pass  The validation or not if you pass the module
     */
    Grade(double points, boolean pass) {
        this.points = points;
        this.pass = pass;
    }

    /**
     * Returns the grade.
     * @return points
     */
    public double getPoints(){     
        return points;
    }

    /**
     * Returns true if you have a passing grade.
     * @return pass
     */
    public boolean isPass(){
        return pass;
    }

    /**
     * Converts a text value into a Grade.
     * @param text The text representation of grade ("A1,F,...")
     * @return The textgrade corresponding to the given text. 
     * @throws IllegalArgumentException if text is null.
     * @throws IllegalArgumentException if text does'nt match to any grades.
     */
    public static Grade fromString(String text){
        if (text == null){
            throw new IllegalArgumentException("Grade is null !");
            }
        try {
            return Grade.valueOf(text.trim().toUpperCase());
        } catch (IllegalArgumentException e){
            throw new IllegalArgumentException("Unknown grade :" + text);

        }
    }
}
