package Regulations;

import java.util.List;
import Academic.Grade;

public class Postgraduate implements ProgressionRule{
    
    private static final double MIN_QCA = 2.00;

    @Override
    public ProgressionStatus evaluate(double qca, List<Grade> grades){
        if (qca >= MIN_QCA && hasAllCredit(grades)){
            return ProgressionStatus.PROGRESS;
            }
        return ProgressionStatus.DOES_NOT_PROGRESS;
    }

    @Override 
    public String getLevelCode(){
        return "PG";
    }
}
