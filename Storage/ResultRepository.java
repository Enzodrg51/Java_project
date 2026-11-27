package Storage;

import Academic.Grade;
import Academic.Result;
import java.util.ArrayList;
import java.util.List;

/**
 * SStores the module results of the students in a CSV file
 * format: studentID,moduleCode,academicYear,semester,grade
 * @author Enzo DORIGO/Antoine DOUINE
 */
public class ResultRepository extends CsvRepository<Result> {
    
    /**
     * Creates a repository for the results CSV file
     * @param filePath the path of the CSV file
     */
    public ResultRepository(String filePath) {
        super(filePath);
    }

    /**
     * Finds all the results of a student
     * @param studentID the ID of the student
     * @return the results of this student in a list
     */
    public List<Result> findByStudent(int studentID) {
        List<Result> results = new ArrayList<>();
        for (Result r : findAll()) {
            if (r.getStudentId() == studentID) {
                results.add(r);
            }
        }
        return results;
    }

    /**
     * Finds all the results recorded for a module for every student
     * @param moduleCode the code of the module
     * @return all the results of this module in a list
     */
    public List<Result> findByModule(String moduleCode) {
        List<Result> results = new ArrayList<>();
        for (Result r : findAll()) {
            if (r.getModulecode().equalsIgnoreCase(moduleCode)) {
                results.add(r);
            }
        }
        return results;
    }

    /**
     * Records a result. If the student already has a result for the same module and academic year, it is replaced by the new one
     * @param result the result to record
     */
    public void saveOrReplace(Result result) {
        List<Result> all = findAll();
        for (int i = 0; i < all.size(); i++) {
            Result r = all.get(i);
            if (r.getStudentId() == result.getStudentId() && r.getModulecode().equalsIgnoreCase(result.getModulecode()) && r.getAcademicYear().equals(result.getAcademicYear())) {
                all.set(i, result);
                saveAll(all);
                return;
            }
        }
        add(result);
    }

    /**
     * Returns the header line of the result CSV file
     * @return the format: "studentID,moduleCode,academicYear,semester,grade"
     */
    @Override
    protected String header() {
        return "studentID,moduleCode,academicYear,semester,grade";
    }

    /**
     * Builds a result from the fields of one line of the CSV file
     * @param fields the values of one CSV line: studentID,moduleCode,academicYear,semester,grade
     * @throws NumberFormatException if the student ID or the semester is not a valid number
     * @throws IllegalArgumentException if the grade is not a valid grade
     * @throws ArrayIndexOutOfBoundsException if the line has fewer than five fields
     */
    @Override
    protected Result parse(String[] fields) {
        int studentID = Integer.parseInt(fields[0].trim());
        String moduleCode = fields[1].trim();
        String academicYear = fields[2].trim();
        int semester = Integer.parseInt(fields[3].trim());
        Grade grade = Grade.fromString(fields[4]);
        return new Result(studentID, moduleCode, academicYear, semester, grade);
    }

    /**
     * Converts a result into one line of CSV file
     * @param r the result to convert
     * @return the CSV line
     */
    @Override
    protected String format(Result r) {
        return r.getStudentId() + "," + r.getModulecode() + "," + r.getAcademicYear() + "," + r.getSemester() + "," + r.getGrade().name(); 
    }
}
