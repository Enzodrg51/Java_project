package Regulations;

public interface ProgressionRule {
    public ProgressionStatus evaluate(double qca, int failedModules);

    public String getLevelCode();
}
