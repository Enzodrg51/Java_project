package Regulations;

public class Undergraduate implements ProgressionRule{

    private static final double min_QCA = 2.00;

    public ProgressionStatus evaluate(double QCA,int failedModules){
        if (QCA < min_QCA){
            return ProgressionStatus.DOES_NOT_PROGRESS;
            }
        return ProgressionStatus.PROGRESS;
        }

    public String getLevelCode(){
        return "UG";
    } 
}