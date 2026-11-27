package Regulations;

/**
 * Result of a progression review: the student either meets the minimum academic standard and progresses or not
 * @author Enzo DORIGO/Antoine DOUINE
 */
public enum ProgressionStatus {
    /** The student meets the minimum academic standard and progresses */
    PROGRESS("Progresses"),
    /** The student does not meet the minimum academic standard */
    DOES_NOT_PROGRESS("Does not progress");
    /** Text displayed in transcripts and exam boeard reports */
    private String label;

    /**
     * Creates a progression status with its display text
     * @param label the text displayed to the user
     */
    ProgressionStatus(String label) {
        this.label = label;
    }

    /**
     * Returns the text displayed to the user for this status
     * @return the label
     */
    public String getLabel() {
        return label;
    }
}
