package Regulations;

/**
 * Undergraduate class evaluates if an undergraduate student progress or not.
 * @author Enzo DORIGO/Antoine DOUINE 
 */
public class Undergraduate implements ProgressionRule{
    /** Minimum cumulative QCA required to progress */
    private static final double MIN_QCA = 2.00;

    /**
     * Decides if an undergraduate student progresses
     * @param qca the cumulative QCA of the student
     * @param failedModules the number of failed modules
     * @return PROGRESS if all conditions ar met, DOES_NOT_PROGRESS otherwise
     */
    @Override
    public ProgressionStatus evaluate(double qca,int failedModules){
        if (qca >= MIN_QCA && failedModules == 0){
            return ProgressionStatus.PROGRESS;
            }
        return ProgressionStatus.DOES_NOT_PROGRESS;
    }

    /**
     * Returns the code of this rule
     * @return "UG"
     */
    @Override
    public String getLevelCode(){
        return "UG";
    } 
}