public class Student {
    private final int id;
    private String name;
    private double mathGrade;
    private double scienceGrade;
    

    private static int studentCount = 0;


    Student(int id, String name) {
        this.id = id;
        this.name = name;
        mathGrade = 0;
        scienceGrade = 0;
        studentCount++;
    }
    
    public Student(int id, String name, double mathGrade, double scienceGrade) {

        this.id = id;
        this.name = name;

        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);

        studentCount++;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMathGrade() {
        return mathGrade;
    }

    public double getScienceGrade() {
        return scienceGrade;
    }

    public static int getStudentCount() {
        return studentCount;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMathGrade(double mathGrade) {
        if (mathGrade < 0 || mathGrade > 100) {
            System.out.println("Math grade must be between 0 and 100.");
        }
        this.mathGrade = mathGrade;
    }

    public void setScienceGrade(double scienceGrade) {
        if (scienceGrade < 0 || scienceGrade > 100) {
            System.out.println("Science grade must be between 0 and 100.");
        }
        this.scienceGrade = scienceGrade;
    }

    public double getAverage() {
        return (mathGrade + scienceGrade) / 2;
    }

    public String getStatus() {
        if (getAverage() >= 60) {
            return "Pass";
        } else {
            return "Fail";
        }
    }

    public void displayInfo() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Math Grade: " + mathGrade);
        System.out.println("Science Grade: " + scienceGrade);
        System.out.println("Average: " + getAverage());
        System.out.println("Status: " + getStatus());
    }
}