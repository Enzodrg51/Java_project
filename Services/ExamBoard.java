package Services;

import Academic.Module;
import Academic.Programme;
import Academic.Result;
import Regulations.ProgressionStatus;
import java.util.List;
import java.util.Map;

/**
 * Exam board of a department
 * @author Enzo DORIGO/Antoine DOUINE
 */
public class ExamBoard {
    /** Calculates the cumulative QCA of the student */
    private final QcaCalculator qcaCalculator;

    /**
     * Creates an exam board
     * @param qcaCalculator the calculator used to get the cumulative QCA of a student
     */
    public ExamBoard(QcaCalculator qcaCalculator) {
        this.qcaCalculator = qcaCalculator;
    }

    /**
     * Counts the modules in which no credits were awarded
     * @param results the results of the student
     * @return the number of results without credit awarded
     */
    public int countFailedModules(List<Result> results) {
        int failed = 0;
        for (Result r : results) {
            if (!r.isPass()) {
                failed++;
            }
        }
        return failed;
    }
    
    /**
     * Decides whether a student progresses
     * @param programme the programme of the student
     * @param results all the results of the student up to the semester reviewed
     * @param modules all modules indexed by their code to find the credits
     * @return the progression status of the student
     */
    public ProgressionStatus evaluate(Programme programme, List<Result> results, Map<String, Module> modules) {
        double cumulativeQca = qcaCalculator.programmeQca(results, modules);
        int failedModules = countFailedModules(results);
        return programme.evaluate(cumulativeQca, failedModules);
    }
}
