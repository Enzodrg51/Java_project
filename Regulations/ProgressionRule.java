package Regulations;

import java.util.List;
import Academic.Grade;

public interface ProgressionRule {
    public ProgressionStatus evaluate(double qca, List<Grade> grades);

    public String getLevelCode();

    default boolean hasAllCredit(List<Grade> grades) {
        for (Grade g : grades) {
            if (!g.isPass()) {
                return false;
            }
        }
        return true;
    }
}
