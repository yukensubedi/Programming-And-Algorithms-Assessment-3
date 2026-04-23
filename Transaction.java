public class Transaction {
    private int transactionId;
    private int employeeId;
    private String type;
    private double amount;
    private String reason;

    public Transaction(int transactionId, int employeeId, String type, double amount, String reason) {
        this.transactionId = transactionId;
        this.employeeId = employeeId;
        this.type = type;
        this.amount = amount;
        this.reason = reason;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getReason() {
        return reason;
    }

    @Override
    public String toString() {
        return "Transaction ID: " + transactionId +
               ", Employee ID: " + employeeId +
               ", Type: " + type +
               ", Amount: " + amount +
               ", Reason: " + reason;
    }
}