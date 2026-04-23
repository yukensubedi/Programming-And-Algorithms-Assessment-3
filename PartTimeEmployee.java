public class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    public PartTimeEmployee(int id, String name, int age, String phone,
                            String department, String position,
                            double performanceScore, String status,
                            double hourlyRate, int hoursWorked) {
        super(id, name, age, phone, department, position, performanceScore, status);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public void setHoursWorked(int hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public Transaction applyRewardOrPenalty(int transactionId) {
        if (getPerformanceScore() >= 85) {
            double reward = calculatePay() * 0.08;
            return new Transaction(transactionId, getId(), "Reward", reward,
                    "Excellent performance reward");
        } else if (getPerformanceScore() < 50) {
            double penalty = calculatePay() * 0.03;
            return new Transaction(transactionId, getId(), "Penalty", penalty,
                    "Low performance penalty");
        }
        return new Transaction(transactionId, getId(), "No Action", 0,
                "Performance satisfactory");
    }

    @Override
    public void displayInfo() {
        System.out.println("==================================================");
        System.out.println("Employee Type     : Part-Time");
        super.displayInfo();
        System.out.println("Hourly Rate       : " + hourlyRate);
        System.out.println("Hours Worked      : " + hoursWorked);
        System.out.println("Total Pay         : " + calculatePay());
        System.out.println("==================================================");
    }
}