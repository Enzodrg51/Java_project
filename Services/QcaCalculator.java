package Services;

import Academic.Module;
import Academic.Result;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


/**
 * Class to calcul the QCA
 * @author Enzo DORIGO/Antoine DOUINE
 */
public class QcaCalculator {

    /**
     * Weighted average of the grade points of the given results.
     * @param results
     * @param modules
     * @return qca the average of the grade points
     */
    private double compute(List<Result> results, Map<String, Module> modules){
        double totPoints = 0;
        int totCredits = 0;

        for(Result r :results){
            Module m = modules.get(r.getModulecode());
            if (m == null){
                continue;
            }

            totPoints += r.getGrade().getPoints() * m.getCredits();
            totCredits += m.getCredits();
        }
        if (totCredits == 0){
            return 0;
        }
        double qca = totPoints / totCredits;
        return qca;
    }
    
    /**
     * @param results
     * @param modules
     * @param year
     * @param semester
     * @return compute(selected,modules) the Qca of one semester of one academic year.
     */
    public double semesterQca(List<Result> results, Map<String, Module> modules, String year, int semester){
        List<Result> selected = new ArrayList<>();
        for(Result r : results){
            if (r.getAcademicYear().equals(year) && r.getSemester() == semester){
                selected.add(r);
            }
        }

        return compute(selected,modules);
    }

    /**
     * @param results
     * @param modules
     * @param year
     * @return compute(selected,modules) the Qca over the whole programme
     */
    public double yearQca(List<Result> results,Map<String, Module> modules,String year) {
        List<Result> selected = new ArrayList<>();
        for (Result r : results){
            if(r.getAcademicYear().equals(year)){
                selected.add(r);
            }
        }
        return compute(selected, modules);
    }

    
    /**
     * @param results
     * @param modules
     * @return compute(results,modules) the Qca over the whole programme
     */
    public double programmeQca(List<Result> results, Map<String , Module> modules){
        return compute(results,modules);
    }
}
