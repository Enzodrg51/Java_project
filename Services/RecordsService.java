package Services;

import Storage.*;
import Academic.*;
import Academic.Module;
import Regulations.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Single entry point of the student records system. The menus only call this class.
 * @author Enzo DORIGO/Antoine DOUINE
 */
public class RecordsService {
    /** Students stored in students.csv */
    private final StudentRepository students;
    /** Students stored in teachers.csv */
    private final TeacherRepository teachers;
    /** Students stored in departments.csv */
    private final DepartmentRepository departments;
    /** Students stored in programmes.csv */
    private final ProgrammeRepository programmes;
    /** Students stored in modules.csv */
    private final ModuleRepository modules;
    /** Students stored in results.csv */
    private final ResultRepository results;
    /** Calculates semester, year and cumulative QCA */
    private final QcaCalculator qcaCalculator;
    /** Builds tne transcripts of the students */
    private final TranscriptGenerator transcriptGenerator;
    /** Decides the progression status of the students */
    private final ExamBoard examBoard;

    /**
     * Creates the service and open or create all the CSV files of the data folder
     * @param dataFolder the folder containing all CSV files
     */
    public RecordsService(String dataFolder) {
        this.students = new StudentRepository(dataFolder + "/students.csv");
        this.teachers = new TeacherRepository(dataFolder + "/teachers.csv");
        this.departments = new DepartmentRepository(dataFolder + "/departments.csv");
        this.programmes = new ProgrammeRepository(dataFolder + "/programmes.csv");
        this.modules = new ModuleRepository(dataFolder + "/modules.csv");
        this.results = new ResultRepository(dataFolder + "/results.csv");
        this.qcaCalculator = new QcaCalculator();
        this.transcriptGenerator = new TranscriptGenerator(qcaCalculator);
        this.examBoard = new ExamBoard(qcaCalculator); 
    }



    /**
     * Finds a student
     * @param ID the student ID
     * @return the student
     * @throws IllegalArgumentException if the student does not exist
     */
    public Student getStudent(int ID) {
        Student s = students.findByID(ID);
        if (s == null) {
            throw new IllegalArgumentException("No student with this ID");
        }
        return s;
    }

    /**
     * Finds a teacher
     * @param ID the teacher ID
     * @return the teacher
     * @throws IllegalArgumentException if the teacher does not exist
     */
    public Teacher getTeacher(int ID) {
        Teacher t = teachers.findById(ID);
        if (t == null) {
            throw new IllegalArgumentException("No teacher with this ID");
        }
        return t;
    }

    /**
     * Finds a department
     * @param code the department code
     * @return the department
     * @throws IllegalArgumentException if the deârtment does not exist
     */
    public Department getDepartment(String code) {
        Department d = departments.findByCode(code);
        if (d == null) {
            throw new IllegalArgumentException("No department with this code");
        }
        return d;
    }

    /**
     * Returns the modules a teacher is responsible for
     * @param teacherID the teacher ID
     * @return the modules of this teacher
     */
    public List<Module> getModuleTaughtBy(int teacherID) {
        return modules.findByTeacherId(teacherID);
    }

    /**
     * Returns the students whose programme contains a module
     * @param moduleCode the module code
     * @return the students taking this module
     */
    public List<Student> getStudentInModule(String moduleCode) {
        List<Student> s = new ArrayList<>();
        for (Student student : students.findAll()) {
            if (student.isRegistered()) {
                Programme p = programmes.findByCode(student.getProgrammeCode());
                if (p != null && p.getModuleCodes().contains(moduleCode)) {
                    s.add(student);
                }
            }
        }
        return s;
    }

    /**
     * Builds the transcript of a student
     * @param studentID the student ID
     * @return the transcript
     * @throws IllegalArgumentException if the student does not exist or is not registered
     */
    public String getTranscript(int studentID) {
        Student s = getStudent(studentID);
        Programme p = getProgrammeOf(s);
        return transcriptGenerator.generate(s, p, results.findByStudent(studentID), modules.asMap());
    }

    /**
     * Returns the programme of a registered student
     * @param s the student
     * @return the programme of the student
     * @throws IllegalArgumentException if the studetn is not registered in a programme
     */
    private Programme getProgrammeOf(Student s) {
        if (!s.isRegistered()) {
            throw new IllegalArgumentException("This student is not registered in a programme");
        }
        Programme p = programmes.findByCode(s.getProgrammeCode());
        if (p == null) {
            throw new IllegalArgumentException("No programme with this code");
        }
        return p;
    }

    /**
     * Returns the students registered in a programme
     * @param programmeCode the code of the programme
     * @return the students of this programme
     */
    private List<Student> getStudentOnProgramme(String programmeCode) {
        List<Student> s = new ArrayList<>();
        for (Student student : students.findAll()) {
            if (student.getProgrammeCode().equalsIgnoreCase(programmeCode)) {
                s.add(student);
            }
        }
        return s;
    }

    /**
     * Returns the results of a student up to a given semester included every result of an earlier academic year and the results of the given year up to the given semester.
     * @param studentID the student ID
     * @param academicYear the academic year
     * @param semester the last semester to include in that year
     * @return the results obtained up to that semester
     */
    private List<Result> resultUpTo(int studentID, String academicYear, int semester) {
        List<Result> result = new ArrayList<>();
        for (Result r : results.findByStudent(studentID)) {
            int comparison = r.getAcademicYear().compareTo(academicYear);
            if (comparison < 0) {
                result.add(r);
            }
            else if (comparison == 0 && r.getSemester() <= semester) {
                result.add(r);
            }
        }
        return result;
    }



    /**
     * Adds a new student, not yet registerd on any programme
     * @param ID the student ID
     * @param name the name of the student
     * @throws IllegalArgumentException if a student with this ID already exist
     */
    public void addStudent(int ID, String name) {
        if (students.exists(ID)) {
            throw new IllegalArgumentException("A student with this ID already exists");
        }
        students.add(new Student(name, ID, "", 1));
    }

    /**
     * Adds a new programme with no modules yet
     * @param code the code of the programme
     * @param name the name of the programme
     * @param durationYears the number of years of the programme
     * @param departmentCode the code of the department running the programme
     * @param level "UG" for undergraduate or "PG" for postgraduate
     * @throws IllegalArgumentException if the code is already used, if a department does not exist or if the level is unknown
     */
    public void addProgramme(String code, String name, int durationYears, String departmentCode, String level) {
        if (programmes.exists(code)) {
            throw new IllegalArgumentException("A programme with this code already exists");
        }
        if (!departments.exists(departmentCode)) {
            throw new IllegalArgumentException("No department with this code");
        }
        ProgressionRule rule;
        if (level.equalsIgnoreCase("UG")) {
            rule = new Undergraduate();
        }
        else if (level.equalsIgnoreCase("PG")) {
            rule = new Postgraduate();
        }
        else {
            throw new IllegalArgumentException("The level must be UG or PG");
        }
        programmes.add(new Programme(code, name, durationYears, departmentCode, rule));
    }

    /**
     * Adds a new module and adds it to a programme
     * @param code the module code
     * @param name the module name
     * @param credits the number of credits of the module
     * @param semester the semester in wich the module is.
     * @param teacherID the ID of the teacher responsible of the module
     * @param programmeCode the code of the programme the module belongs to
     * @throws IllegalArgumentException if the code is already used, the semester is not 1 or 2, the teacher or the programme does not exist
     */
    public void addModule(String code, String name, int credits, int semester, int teacherID, String programmeCode) {
        if (modules.exists(code)) {
            throw new IllegalArgumentException("A module with this code already exists");
        }
        if (semester != 1 && semester != 2) {
            throw new IllegalArgumentException("The semester must be 1 or 2");
        }
        if (!teachers.exists(teacherID)) {
            throw new IllegalArgumentException("No teacher with this ID");
        }
        Programme p = programmes.findByCode(programmeCode);
        if (p == null) {
            throw new IllegalArgumentException("No programme with this code");
        }
        modules.add(new Module(code, name, credits, semester, teacherID));
        p.addModule(code);
        programmes.update(p);
    }

    /**
     * Register a student on a programme
     * @param studentID the student ID
     * @param programmeCode the programme code
     * @throws IllegalArgumentException if the student or the programme does not exist or if the student is already registered
     */
    public void registerStudent(int studentID, String programmeCode) {
        Student s = getStudent(studentID);
        if (s.isRegistered()) {
            throw new IllegalArgumentException("This student is already registered to a programme");
        }
        if (!programmes.exists(programmeCode)) {
            throw new IllegalArgumentException("No programme with this code");
        }
        s.setProgrammeCode(programmeCode);
        students.update(s);
    }

    /**
     * Records the grade of a student in a module
     * @param teacherID the teacher ID
     * @param studentID the student ID
     * @param moduleCode the module code
     * @param academicYear the academic year
     * @param grade the grade obtained
     * @throws IllegalArgumentException if the student or the module does not exist, if the teacher is not responsible of the module, if the module is not a part of the student's programme
     */
    public void recordResult(int teacherID, int studentID, String moduleCode, String academicYear, Grade grade) {
        Student s = getStudent(studentID);
        Module m = modules.findByCode(moduleCode);
        if (m == null) {
            throw new IllegalArgumentException("No module with this code");
        }
        if (m.getTeacherId() != teacherID) {
            throw new IllegalArgumentException("This teacher is not responsible for this module");
        }
        Programme p = getProgrammeOf(s);
        if (!p.getModuleCodes().contains(m.getCode())) {
            throw new IllegalArgumentException("This module is not part of the programme of this student");
        }
        results.saveOrReplace(new Result(studentID, m.getCode(), academicYear, m.getSemester(), grade));
    }



    /**
     * Calculates the QCA of a student for one semester
     * @param studentID the student ID
     * @param academicYear the academic year
     * @param semester the semester
     * @return the semester QCA or 0 if the student has no result in that semester
     * @throws IllegalArgumentException if the student does not exist
     */
    public double getSemesterQca(int studentID, String academicYear, int semester) {
        getStudent(studentID);
        return qcaCalculator.semesterQca(results.findByStudent(studentID), modules.asMap(), academicYear, semester);
    }

    /**
     * Calculates the QCA of a student for one academic year
     * @param studentID the student ID
     * @param academicYear the academic year
     * @return the year QCA or 0 if the student has no result that year
     * @throws IllegalArgumentException if the student does not exist
     */
    public double getYearQca(int studentID, String academicYear) {
        getStudent(studentID);
        return qcaCalculator.yearQca(results.findByStudent(studentID), modules.asMap(), academicYear);
    }

    /**
     * Calculates the cumulative QCA of a student over all the results of their programme
     * @param studentID the student ID
     * @return the cumulative QCA or 0 if the student has no result
     * @throws IllegalArgumentException if the student does not exist
     */
    public double getOverallQca(int studentID) {
        getStudent(studentID);
        return qcaCalculator.programmeQca(results.findByStudent(studentID), modules.asMap());
    }



    /**
     * Decides whether a student progresses at the end of a semester, using all the results obtained in the programme up to that semester
     * @param studentID the ID of the student
     * @param academicYear the academic year
     * @param semester the semester
     * @return the progression status of the student
     * @throws IllegalArgumentException if the student does not exist of is not registered
     */
    public ProgressionStatus getProgressionStatus(int studentID, String academicYear, int semester) {
        Student s = getStudent(studentID);
        Programme p = getProgrammeOf(s);
        List<Result> r = resultUpTo(studentID, academicYear, semester);
        return examBoard.evaluate(p, r, modules.asMap());
    }

    /**
     * Holds an exam board for a department: reviexs every student registered on the department's programmes and reports their cumulative QCA and progression status
     * Students who do not progress ar flagged
     * @param departmentCode the code of the department
     * @param academicYear the academic year
     * @param semester the semester
     * @return the report of the exam board
     * @throws IllegalArgumentException if the department does not exist
     */
    public String holdExamBoard(String departmentCode, String academicYear, int semester) {
        Department d = departments.findByCode(departmentCode);
        if (d == null) {
            throw new IllegalArgumentException("No department with this code");
        }
        Map<String, Module> moduleMap = modules.asMap();
        StringBuilder report = new StringBuilder();
        report.append("Exam board - ").append(d.getName()).append(" - ").append(academicYear).append(" semester ").append(semester).append("\n");

        for (Programme p : programmes.findByDepartment(departmentCode)) {
            report.append("\n").append(p).append("\n");
            for (Student s : getStudentOnProgramme(p.getCode())) {
                List<Result> r = resultUpTo(s.getID(), academicYear, semester);
                double qca = qcaCalculator.programmeQca(r, moduleMap);
                ProgressionStatus status = examBoard.evaluate(p, r, moduleMap);

                report.append(String.format(" %-30s QCA %.2f %s", s, qca, status.getLabel()));
                if (status == ProgressionStatus.DOES_NOT_PROGRESS) {
                    report.append("  <- below minimum standard");
                }
                report.append("\n");
            }
        }
        return report.toString();
    }
}