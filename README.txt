UL Student Records System - Help:
CS4013 Project, University of Limerick
Students:   Enzo DORIGO     -  26283395
            Antoine DOUINE  -  26243121

_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_

I. Presentation of the project:
    This project is a command-line application that manages
    the academic records of University of Limerick students: 
    it stores module results, calculates QCA, generates 
    transcripts and identifies the students who do not meet 
    the minimum academic standard to progress. All the data 
    is stored in CSV files.

II. Compile and run the code:
    Open a terminal in the Java_project folder (the folder
    that contains data/), then run:

    javac -d out Academic/*.java Regulations/*.java Storage/*.java Services/*.java Menu/*.java

    java -cp out Menu.Main

    The program must be started from the Java_project folder,
    because it read and write the CSV files of the data
    folder from there.

III. Using the application:
    At start-up, choose your role. Type the number of an 
    option and press Enter. Invalid input (like letters,
    unknown grade or wrong format) is refused and the 
    question is asked again.

    1. Student
        Log in with your student ID (e.g. 24100001).
        If this ID is in the csv file, you can choose:

            -> 1: View my transcript | all your results by
            academic year and semester, with the semester,
            year and overall QCA.
    
    2. Teacher
        Log in with your teacher ID (e.g. 10000001).
        If this ID is in the CSV file, you can choose:

            -> 1: Submit results for a module | choose one
            of the modules you are responsible for, type the 
            academic year (format: 2026/27), then the grade 
            (A1, A2, B1, B2, B3, C1, C2, C3, D1, F or NG)
            of each student taking the module. A grade 
            already recorded for the same module and year is
            replaced.

            -> 2: Look up a student transcript | display the
            transcript of any student.
    
    3. Department
        Log in with the department ID (e.g. 1001).
        If this ID is in the CSV file, you can choose:

            -> 1: Add a student | a new student, not yet 
            registered on a programme.

            -> 2: Add a programme | a programme of your
            department, with its level (UG or PG).

            -> 3: Add a module | a new module, its 
            responsible teacher and the programme it 
            belongs to.

            -> 4: Register a student on a programme.

            -> 5: Hold an exam board | choose an academic 
            year and a semester, the report list every 
            student of your department's programmes with 
            their cumulative QCA and progression status, 
            and flags the student who do not progress.
    
    For every menu, choose 0 to go back or to quit from the
    main menu.

IV. Test data:
    The data folder already contains test data:

        -> data/departments.csv | it contains all data of 
        the departments (ID, code, name).

        -> data/modules.csv | it contains all data of the
        modules. (code, name, credits, semester, teacherID).

        -> data/programmes.csv | it contains all data of
        the programmes. (code, name, durationYears, 
        departmentCode, level, moduleCodes).

        -> data/results.csv | it contains all data of the 
        results of all students in every modules or year. 
        (studentID, moduleCode, academicYear, semester, 
        grade).

        -> data/students.csv | it contains all data of the
        students. (ID, name, programmeCode, currentYear).

        -> data/teachers.csv | it contains all data of the
        teachers. (ID, name, departmentCode).
    
    Suggested demonstration: option 3, ID: 1001, option 5, 
    academic year 2026/27, semester 1.

    The full list of test cases is given in ASSUMPTIONS.txt

V. Project structure:
    Folder:
        -> Academic: contains domain classes (User, Student,
        Teacher, Department, Programme, Module, Result, Grade).

        -> Regulations: contains progression rules 
        (ProgressionRule, ProgressionStatus, Undergraduate,
        Postgraduate).

        -> Storage: contains all classes to manage the CSV 
        files (CsvRepository and one class per CSV file).

        -> Services: all the logic of the application 
        (RecordsService, QcaCalculator, TranscriptGenerator,
        ExamBoard).

        -> Menu: Command-line interface (Main, InputMenu and
        one menu per role).

        -> data: the six CSV files.

        -> docs: Javadoc files.

VI. Documentation:
    Javadoc: open docs/index.html . To generate it again from
    the Java_project folder type this command in the terminal:

    javadoc -d docs -subpackages Academic:Regulations:Storage:Services:Menu
    
    Implemented rules and assumptions: see ASSUMPTIONS.txt

VII. Notes:
    -> CSV values must not contain "," or ";".

    -> if a CSV file is missing, it is created empty (with its
    header line) when the program starts.

    -> Departments and teachers can only be added by editing
    the CSV files. 
    To add a department:
        Open data/departments.csv, write the ID,code,name in
        this order and separate all the information with ",".
        (e.g. format: 1004,TD,Test department).Please ensure 
        that you use a different ID for each department and 
        that it consists of 4 digits.

    To add a teacher:
        Open data/teachers.csv, write the ID,name,departmentCode
        in this order and separate all the information with ",".
        (e.g. format: 10102020,Yannick Holland, TD). Please ensure 
        that you use a different ID for each teacher and that it
        consists of 8 digits.