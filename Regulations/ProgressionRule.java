package Regulations;

/**
 * Rule deciding if a student meets the minimum academic standard to progress
 * @author Enzo DORIGO/Antoine DOUINE
 */
public interface ProgressionRule {
    /**
     * Decides if a student progresses
     * @param qca the cumulative QCA of the student
     * @param failedModules the number of failed modules
     * @return PROGRESS if the student meets the minimum standards, DOES_NOT_PROGRESS otherwise
     */
    public ProgressionStatus evaluate(double qca, int failedModules);

    /**
     * Returns the cpde used to identify this rule in programmes.csv
     * @return "UG" for undergraduate or "PG" for postgraduate
     */
    public String getLevelCode();
}
