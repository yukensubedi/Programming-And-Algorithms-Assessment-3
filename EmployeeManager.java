import java.io.*;
import java.util.ArrayList;

public class EmployeeManager {
    private ArrayList<Employee> employees;
    private ArrayList<Transaction> transactions;
    private int transactionCounter;

    public EmployeeManager() {
        employees = new ArrayList<>();
        transactions = new ArrayList<>();
        transactionCounter = 1;
    }

    public void addEmployee(Employee employee) {
        if (searchEmployeeById(employee.getId()) != null) {
            System.out.println("[ERROR] Employee with this ID already exists.");
            return;
        }
        employees.add(employee);
        System.out.println("[SUCCESS] Employee added successfully.");
    }

    public void viewAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("[INFO] No employee records found.");
            return;
        }

        for (Employee employee : employees) {
            employee.displayInfo();
        }
    }

    public Employee searchEmployeeById(int id) {
        for (Employee employee : employees) {
            if (employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }

    public ArrayList<Employee> searchEmployeeByName(String name) {
        ArrayList<Employee> result = new ArrayList<>();

        for (Employee employee : employees) {
            if (employee.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(employee);
            }
        }

        return result;
    }

    public boolean updateEmployee(int id, String name, int age, String phone,
                                  String department, String position,
                                  double performanceScore, String status) {
        Employee employee = searchEmployeeById(id);

        if (employee == null) {
            System.out.println("[ERROR] Employee not found.");
            return false;
        }

        employee.setName(name);
        employee.setAge(age);
        employee.setPhone(phone);
        employee.setDepartment(department);
        employee.setPosition(position);
        employee.setPerformanceScore(performanceScore);
        employee.setStatus(status);

        System.out.println("[SUCCESS] Employee updated successfully.");
        return true;
    }

    public boolean deleteEmployee(int id) {
        Employee employee = searchEmployeeById(id);

        if (employee != null) {
            employees.remove(employee);
            System.out.println("[SUCCESS] Employee deleted successfully.");
            return true;
        }

        System.out.println("[ERROR] Employee not found.");
        return false;
    }

    public void runPeriodicEvaluation() {
        if (employees.isEmpty()) {
            System.out.println("[ERROR] No employees available for evaluation.");
            return;
        }

        for (Employee employee : employees) {
            Transaction transaction = employee.applyRewardOrPenalty(transactionCounter++);
            transactions.add(transaction);
        }

        System.out.println("[SUCCESS] Periodic evaluation completed.");
    }

    public void viewTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("[INFO] No transactions available.");
            return;
        }

        System.out.println("\n==================================================");
        System.out.println("               TRANSACTION RECORDS                ");
        System.out.println("==================================================");

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }

        System.out.println("==================================================");
    }

    public void loadFromFile(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            boolean firstLine = true;
            employees.clear();

            while ((line = br.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                String[] data = line.split(",");

                if (data.length < 11) {
                    System.out.println("[INFO] Skipping invalid record: " + line);
                    continue;
                }

                String type = data[0].trim();
                int id = Integer.parseInt(data[1].trim());
                String name = data[2].trim();
                int age = Integer.parseInt(data[3].trim());
                String phone = data[4].trim();
                String department = data[5].trim();
                String position = data[6].trim();
                double performanceScore = Double.parseDouble(data[7].trim());
                String status = data[8].trim();

                if (type.equalsIgnoreCase("FullTime")) {
                    double monthlySalary = Double.parseDouble(data[9].trim());
                    double bonus = Double.parseDouble(data[10].trim());

                    employees.add(new FullTimeEmployee(
                            id, name, age, phone, department, position,
                            performanceScore, status, monthlySalary, bonus
                    ));
                } else if (type.equalsIgnoreCase("PartTime")) {
                    double hourlyRate = Double.parseDouble(data[9].trim());
                    int hoursWorked = Integer.parseInt(data[10].trim());

                    employees.add(new PartTimeEmployee(
                            id, name, age, phone, department, position,
                            performanceScore, status, hourlyRate, hoursWorked
                    ));
                } else {
                    System.out.println("[INFO] Unknown employee type skipped: " + type);
                }
            }

            System.out.println("[SUCCESS] Employees loaded successfully from file.");
        } catch (FileNotFoundException e) {
            System.out.println("[ERROR] File not found: " + fileName);
        } catch (IOException e) {
            System.out.println("[ERROR] Error reading file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Invalid number format in file.");
        }
    }

    public void saveToFile(String fileName) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println("type,id,name,age,phone,department,position,performanceScore,status,payField1,payField2");

            for (Employee employee : employees) {
                if (employee instanceof FullTimeEmployee) {
                    FullTimeEmployee ft = (FullTimeEmployee) employee;
                    writer.println("FullTime," +
                            ft.getId() + "," +
                            ft.getName() + "," +
                            ft.getAge() + "," +
                            ft.getPhone() + "," +
                            ft.getDepartment() + "," +
                            ft.getPosition() + "," +
                            ft.getPerformanceScore() + "," +
                            ft.getStatus() + "," +
                            ft.getMonthlySalary() + "," +
                            ft.getBonus());
                } else if (employee instanceof PartTimeEmployee) {
                    PartTimeEmployee pt = (PartTimeEmployee) employee;
                    writer.println("PartTime," +
                            pt.getId() + "," +
                            pt.getName() + "," +
                            pt.getAge() + "," +
                            pt.getPhone() + "," +
                            pt.getDepartment() + "," +
                            pt.getPosition() + "," +
                            pt.getPerformanceScore() + "," +
                            pt.getStatus() + "," +
                            pt.getHourlyRate() + "," +
                            pt.getHoursWorked());
                }
            }

            System.out.println("[SUCCESS] Employees saved successfully to file.");
        } catch (IOException e) {
            System.out.println("[ERROR] Error writing to file: " + e.getMessage());
        }
    }
}