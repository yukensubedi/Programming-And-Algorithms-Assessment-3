public class FullTimeEmployee extends Employee {
    private double monthlySalary;
    private double bonus;

    public FullTimeEmployee(int id, String name, int age, String phone,
                            String department, String position,
                            double performanceScore, String status,
                            double monthlySalary, double bonus) {
        super(id, name, age, phone, department, position, performanceScore, status);
        this.monthlySalary = monthlySalary;
        this.bonus = bonus;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public double getBonus() {
        return bonus;
    }

    public void setMonthlySalary(double monthlySalary) {
        this.monthlySalary = monthlySalary;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    @Override
    public double calculatePay() {
        return monthlySalary + bonus;
    }

    @Override
    public Transaction applyRewardOrPenalty(int transactionId) {
        if (getPerformanceScore() >= 85) {
            double reward = monthlySalary * 0.10;
            return new Transaction(transactionId, getId(), "Reward", reward,
                    "Excellent performance bonus");
        } else if (getPerformanceScore() < 50) {
            double penalty = monthlySalary * 0.05;
            return new Transaction(transactionId, getId(), "Penalty", penalty,
                    "Low performance penalty");
        }
        return new Transaction(transactionId, getId(), "No Action", 0,
                "Performance satisfactory");
    }

    @Override
    public void displayInfo() {
        System.out.println("==================================================");
        System.out.println("Employee Type     : Full-Time");
        super.displayInfo();
        System.out.println("Monthly Salary    : " + monthlySalary);
        System.out.println("Bonus             : " + bonus);
        System.out.println("Total Pay         : " + calculatePay());
        System.out.println("==================================================");
    }
}