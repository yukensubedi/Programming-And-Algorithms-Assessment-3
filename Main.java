import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static EmployeeManager manager = new EmployeeManager();

    public static void main(String[] args) {
        int choice;

        do {
            showMenu();
            choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    printHeader("LOAD EMPLOYEES FROM FILE");
                    manager.loadFromFile("employees.csv");
                    break;
                case 2:
                    addEmployeeMenu();
                    break;
                case 3:
                    printHeader("VIEW ALL EMPLOYEES");
                    manager.viewAllEmployees();
                    break;
                case 4:
                    searchByIdMenu();
                    break;
                case 5:
                    searchByNameMenu();
                    break;
                case 6:
                    updateEmployeeMenu();
                    break;
                case 7:
                    deleteEmployeeMenu();
                    break;
                case 8:
                    printHeader("RUN PERIODIC EVALUATION");
                    manager.runPeriodicEvaluation();
                    break;
                case 9:
                    printHeader("VIEW TRANSACTIONS");
                    manager.viewTransactions();
                    break;
                case 10:
                    printHeader("SAVE EMPLOYEES TO FILE");
                    manager.saveToFile("employees.csv");
                    break;
                case 0:
                    printInfo("Exiting system...");
                    break;
                default:
                    printError("Invalid choice. Please try again.");
            }

        } while (choice != 0);
    }

    public static void showMenu() {
        System.out.println("\n==================================================");
        System.out.println("        EMPLOYEE RECORD MANAGEMENT SYSTEM         ");
        System.out.println("==================================================");
        System.out.println("1.  Load employees from file");
        System.out.println("2.  Add employee");
        System.out.println("3.  View all employees");
        System.out.println("4.  Search employee by ID");
        System.out.println("5.  Search employee by name");
        System.out.println("6.  Update employee");
        System.out.println("7.  Delete employee");
        System.out.println("8.  Run periodic evaluation");
        System.out.println("9.  View transactions");
        System.out.println("10. Save employees to file");
        System.out.println("0.  Exit");
        System.out.println("==================================================");
    }

    public static void printHeader(String title) {
        System.out.println("\n==================================================");
        System.out.println(" " + title);
        System.out.println("==================================================");
    }

    public static void printSuccess(String message) {
        System.out.println("[SUCCESS] " + message);
    }

    public static void printError(String message) {
        System.out.println("[ERROR] " + message);
    }

    public static void printInfo(String message) {
        System.out.println("[INFO] " + message);
    }

    public static void addEmployeeMenu() {
        try {
            printHeader("ADD EMPLOYEE");

            System.out.println("Select employee type:");
            System.out.println("1. Full-Time");
            System.out.println("2. Part-Time");
            int typeChoice = getIntInput("Enter your choice: ");

            int id = getIntInput("Enter employee ID: ");
            scanner.nextLine();

            System.out.print("Enter employee name: ");
            String name = scanner.nextLine();

            int age = getIntInput("Enter employee age: ");
            scanner.nextLine();

            System.out.print("Enter phone number: ");
            String phone = scanner.nextLine();

            System.out.print("Enter department: ");
            String department = scanner.nextLine();

            System.out.print("Enter position: ");
            String position = scanner.nextLine();

            double performanceScore = getDoubleInput("Enter performance score: ");
            scanner.nextLine();

            System.out.print("Enter status (Active/Inactive): ");
            String status = scanner.nextLine();

            if (typeChoice == 1) {
                double monthlySalary = getDoubleInput("Enter monthly salary: ");
                double bonus = getDoubleInput("Enter bonus: ");

                Employee employee = new FullTimeEmployee(
                        id, name, age, phone, department, position,
                        performanceScore, status, monthlySalary, bonus
                );
                manager.addEmployee(employee);

            } else if (typeChoice == 2) {
                double hourlyRate = getDoubleInput("Enter hourly rate: ");
                int hoursWorked = getIntInput("Enter hours worked: ");

                Employee employee = new PartTimeEmployee(
                        id, name, age, phone, department, position,
                        performanceScore, status, hourlyRate, hoursWorked
                );
                manager.addEmployee(employee);

            } else {
                printError("Invalid employee type selected.");
            }

        } catch (Exception e) {
            printError("Unable to add employee: " + e.getMessage());
            scanner.nextLine();
        }
    }

    public static void searchByIdMenu() {
        printHeader("SEARCH EMPLOYEE BY ID");

        int id = getIntInput("Enter employee ID: ");
        Employee employee = manager.searchEmployeeById(id);

        if (employee != null) {
            employee.displayInfo();
        } else {
            printError("Employee not found.");
        }
    }

    public static void searchByNameMenu() {
        printHeader("SEARCH EMPLOYEE BY NAME");

        scanner.nextLine();
        System.out.print("Enter employee name: ");
        String name = scanner.nextLine();

        ArrayList<Employee> result = manager.searchEmployeeByName(name);

        if (result.isEmpty()) {
            printError("No employees found with that name.");
        } else {
            printSuccess("Matching employees found: " + result.size());
            for (Employee employee : result) {
                employee.displayInfo();
            }
        }
    }

    public static void updateEmployeeMenu() {
        printHeader("UPDATE EMPLOYEE");

        int id = getIntInput("Enter employee ID to update: ");
        scanner.nextLine();

        System.out.print("Enter new name: ");
        String name = scanner.nextLine();

        int age = getIntInput("Enter new age: ");
        scanner.nextLine();

        System.out.print("Enter new phone number: ");
        String phone = scanner.nextLine();

        System.out.print("Enter new department: ");
        String department = scanner.nextLine();

        System.out.print("Enter new position: ");
        String position = scanner.nextLine();

        double performanceScore = getDoubleInput("Enter new performance score: ");
        scanner.nextLine();

        System.out.print("Enter new status: ");
        String status = scanner.nextLine();

        manager.updateEmployee(id, name, age, phone, department, position, performanceScore, status);
    }

    public static void deleteEmployeeMenu() {
        printHeader("DELETE EMPLOYEE");

        int id = getIntInput("Enter employee ID to delete: ");
        manager.deleteEmployee(id);
    }

    public static int getIntInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                printError("Invalid input. Please enter an integer.");
                scanner.nextLine();
            }
        }
    }

    public static double getDoubleInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                return scanner.nextDouble();
            } catch (InputMismatchException e) {
                printError("Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }
    }
}