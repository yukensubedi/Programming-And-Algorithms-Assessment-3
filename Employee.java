public abstract class Employee extends Person {
    private String department;
    private String position;
    private double performanceScore;
    private String status;

    public Employee(int id, String name, int age, String phone,
                    String department, String position,
                    double performanceScore, String status) {
        super(id, name, age, phone);
        this.department = department;
        this.position = position;
        this.performanceScore = performanceScore;
        this.status = status;
    }

    public String getDepartment() {
        return department;
    }

    public String getPosition() {
        return position;
    }

    public double getPerformanceScore() {
        return performanceScore;
    }

    public String getStatus() {
        return status;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setPerformanceScore(double performanceScore) {
        this.performanceScore = performanceScore;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String evaluatePerformance() {
        if (performanceScore >= 85) {
            return "Excellent";
        } else if (performanceScore >= 50) {
            return "Satisfactory";
        } else {
            return "Poor";
        }
    }

    public abstract double calculatePay();

    public abstract Transaction applyRewardOrPenalty(int transactionId);

    @Override
    public void displayInfo() {
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Phone: " + getPhone());
        System.out.println("Department: " + department);
        System.out.println("Position: " + position);
        System.out.println("Performance Score: " + performanceScore);
        System.out.println("Status: " + status);
        System.out.println("Evaluation: " + evaluatePerformance());
    }
}