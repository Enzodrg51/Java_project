package Regulations;

/**
 * Postgraduate class evaluates if a postgraduate student progress or not.
 * @author Enzo DORIGO/Antoine DOUINE
 */
public class Postgraduate implements ProgressionRule{
    
    private static final double MIN_QCA = 2.00;

    @Override
    public ProgressionStatus evaluate(double qca, int failedModules){
        if (qca >= MIN_QCA && failedModules == 0){
            return ProgressionStatus.PROGRESS;
        }
        return ProgressionStatus.DOES_NOT_PROGRESS;
    }

    @Override 
    public String getLevelCode(){
        return "PG";
    }
}
