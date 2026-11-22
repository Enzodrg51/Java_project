package Regulations;

public enum ProgressionStatus {
    PROGRESS("Progresses"),
    DOES_NOT_PROGRESS("Does not progress");

    private String label;

    ProgressionStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
