package Services;

/**
 * Class to calcul the QCA
 * @author Enzo Dorigo/Antoine Douine
 */

import Academic.Module;
import Academic.Result;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class QcaCalculator {

    /**
     * Weighted average of the grade points of the given results.
     * @param results
     * @param modules
     * @return qca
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
     * Qca of one semester of one academic year.
     * @param results
     * @param modules
     * @param year
     * @param semester
     * @return compute(selected,modules)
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
     * Qca of one full academic year.
     * @param results
     * @param modules
     * @param year
     * @return compute(selected,modules)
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
     * Qca over the whole programme
     * @param results
     * @param modules
     * @return compute(results,modules)
     */
    public double programmeQca(List<Result> results, Map<String , Module> modules){
        return compute(results,modules);
    }
}
