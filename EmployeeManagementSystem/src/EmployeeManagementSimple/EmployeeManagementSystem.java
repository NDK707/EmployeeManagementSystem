package EmployeeManagementSimple;

import java.util.*;

public class EmployeeManagementSystem {

    // ArrayList: main storage for all employees
    private static List<Employee> employeeList = new ArrayList<>();

    // Stack: keeps a record of recent actions (LIFO -- last action shows first)
    private static Stack<String> actionHistory = new Stack<>();

    // Queue: simulates pending new-hire approvals (FIFO -- first in, first out)
    private static Queue<String> pendingApprovals = new LinkedList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        loadSampleData(); // pre-fill with a few employees so it's demo-ready instantly

        int choice;
        do {
            System.out.println("\n==== Employee Management System ====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. View Employees by Department (HashMap grouping)");
            System.out.println("4. Update Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Find Nth Highest Salary");
            System.out.println("7. View Action History (Stack)");
            System.out.println("8. Queue a New Hire for Approval");
            System.out.println("9. Process Next Approval (Queue)");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID, Name, Department, Salary: ");
                    int id = sc.nextInt();
                    String name = sc.next();
                    String dept = sc.next();
                    double salary = sc.nextDouble();
                    employeeList.add(new Employee(id, name, dept, salary));
                    actionHistory.push("Added employee: " + name);
                    System.out.println("Employee added.");
                    break;

                case 2:
                    employeeList.forEach(System.out::println);
                    break;

                case 3:
                    printGroupedByDepartment();
                    break;

                case 4:
                    System.out.print("Enter Emp ID and new salary: ");
                    int updateId = sc.nextInt();
                    double newSalary = sc.nextDouble();
                    updateSalary(updateId, newSalary);
                    break;

                case 5:
                    System.out.print("Enter Emp ID to delete: ");
                    int delId = sc.nextInt();
                    deleteEmployee(delId);
                    break;

                case 6:
                    System.out.print("Enter N: ");
                    int n = sc.nextInt();
                    findNthHighestSalary(n);
                    break;

                case 7:
                    System.out.println("Recent actions (most recent first):");
                    for (String action : actionHistory) {
                        System.out.println("  " + action);
                    }
                    break;

                case 8:
                    System.out.print("Enter new hire name to queue for approval: ");
                    String hireName = sc.next();
                    pendingApprovals.add(hireName);
                    System.out.println(hireName + " added to approval queue.");
                    break;

                case 9:
                    String next = pendingApprovals.poll();
                    System.out.println(next != null
                            ? "Processing approval for: " + next
                            : "No pending approvals.");
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        sc.close();
    }

    // Groups employees by department using a HashMap<String, List<Employee>>
    private static void printGroupedByDepartment() {
        Map<String, List<Employee>> grouped = new HashMap<>();
        for (Employee e : employeeList) {
            grouped.computeIfAbsent(e.getDepartment(), k -> new ArrayList<>()).add(e);
        }
        for (String dept : grouped.keySet()) {
            System.out.println("\nDepartment: " + dept);
            for (Employee e : grouped.get(dept)) {
                System.out.println("  " + e);
            }
        }
    }

    private static void updateSalary(int empId, double newSalary) {
        for (Employee e : employeeList) {
            if (e.getEmpId() == empId) {
                e.setSalary(newSalary);
                actionHistory.push("Updated salary for ID: " + empId);
                System.out.println("Salary updated.");
                return;
            }
        }
        System.out.println("Employee not found.");
    }

    private static void deleteEmployee(int empId) {
        boolean removed = employeeList.removeIf(e -> e.getEmpId() == empId);
        if (removed) {
            actionHistory.push("Deleted employee ID: " + empId);
            System.out.println("Employee deleted.");
        } else {
            System.out.println("Employee not found.");
        }
    }

    // Sorts a copy of the list by salary descending, then picks index n-1
    // (This is the in-memory equivalent of "ORDER BY salary DESC LIMIT 1 OFFSET n-1" in SQL)
    private static void findNthHighestSalary(int n) {
        List<Employee> sorted = new ArrayList<>(employeeList);
        sorted.sort((a, b) -> Double.compare(b.getSalary(), a.getSalary()));
        if (n <= 0 || n > sorted.size()) {
            System.out.println("No such record.");
            return;
        }
        System.out.println(sorted.get(n - 1));
    }

    private static void loadSampleData() {
        employeeList.add(new Employee(1, "Arun", "IT", 45000));
        employeeList.add(new Employee(2, "Divya", "HR", 38000));
        employeeList.add(new Employee(3, "Karthik", "IT", 52000));
        employeeList.add(new Employee(4, "Meena", "Finance", 41000));
        employeeList.add(new Employee(5, "Suresh", "IT", 60000));
    }
}
