public class Student {
    private String name;
    private String redId;
    private String email;
    private double gpa; // 0.0 - 4.0
    private int units; // 0 - 150

    public Student(String name, String redId, String email, double gpa, int units) {
        // Validate GPA and units boundaries
        if (gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }

        if (units < 0 || units > 150) {
            throw new IllegalArgumentException("Units must be between 0 and 150");
        }

        this.name = name;
        this.redId = redId;
        this.email = email;
        this.gpa = gpa;
        this.units = units;
    }

    // returrns the priority of the student
    public double getPriority() {
        double normalGPA = gpa / 4.0;
        double normalUnits = units / 150.0;
        double priority = (normalGPA * 0.3) + (normalUnits * 0.7);
        return priority;
    }

    public String getName() {
        return name;
    }

    public String getRedId() {
        return redId;
    }

    // Returns the infomration of the student
    public String getInfo() {
        return String.format("Name: %s, Red ID: %s, Email: %s, Priority: %.2f", name, redId, email, getPriority());
    }
}