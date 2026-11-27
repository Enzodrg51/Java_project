package Services;

import Academic.Module;
import Academic.Programme;
import Academic.Result;
import Academic.Student;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/**
 * Builds the text of a student's transcript: results grouped by academic year
 * and semester, with the QCA of each semester, of each year and the overall QCA.
 * @author Enzo DORIGO/Antoine DOUINE
 */
public class TranscriptGenerator {
    
    private QcaCalculator qcaCal;
    
    public TranscriptGenerator(QcaCalculator qcaCal){
        this.qcaCal = qcaCal;
    }

    /**
    * Builds the full transcript of a student.
    * @param student 
    * @param programme
    * @param results
    * @param modules
    * @return the transcript as text
    */
    public String generate(Student student, Programme programme,List<Result> results, Map<String, Module> modules){
       
        StringBuilder sb = new StringBuilder();
        sb.append("Transcript:\n");
        sb.append("Student: ").append(student).append("\n");
        sb.append("Programme: ").append(programme.getName()).append(" ").append(programme.getCode()).append("\n");

        Set<String> years = new TreeSet<>();
        for (Result r : results){
            years.add(r.getAcademicYear());
        }

        if (years.isEmpty()){
            sb.append("No results recorded.\n");
            return sb.toString();
        }

        for (String year : years){
            sb.append("Academic year ").append(year).append("\n");

            for ( int semester = 1; semester <= 2;semester ++){
                List<Result> semResults = new ArrayList<>();
                for (Result r : results){
                    if (r.getAcademicYear().equals(year) && r.getSemester() == semester){
                        semResults.add(r);
                    }
                }

                if (semResults.isEmpty()){
                    continue;
                }

                sb.append("Semester: ").append(semester).append("\n");
                for (Result r : semResults){
                    Module m = modules.get(r.getModulecode());
                    if (m == null){
                        sb.append(" ").append(r.getModulecode()).append(" (unknown module) ")
                        .append(r.getGrade()).append("\n");
                    } else {
                        sb.append(String.format(" %-8s %-30s %2d credits  %s%n",
                    m.getCode(), m.getName(), m.getCredits(), r.getGrade()));
                    }
                }
                double semesterQca = qcaCal.semesterQca(results, modules, year, semester);
                sb.append(String.format(" Semester QCA: %.2f%n", semesterQca));
            }
            double yearQca = qcaCal.yearQca(results, modules, year);
            sb.append(String.format(" Year QCA: %.2f%n", yearQca));
        }   
        double overallQca = qcaCal.programmeQca(results, modules);
        sb.append("\nOverall QCA: ").append(String.format("%.2f", overallQca)).append("\n");
        return sb.toString();
    }
}
