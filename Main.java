import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        dao.loadEmployees();

        int choice;

        do {

            System.out.println("\n===== EMPLOYEE DEPARTMENT MANAGEMENT =====");
            System.out.println("1. Display All Employees");
            System.out.println("2. Search Employee");
            System.out.println("3. Check Employee ID");
            System.out.println("4. Update Employee Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Display Employees by Department");
            System.out.println("7. Insert New Employee");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    dao.displayEmployees();
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    int searchId = sc.nextInt();

                    dao.searchEmployee(searchId);
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    int checkId = sc.nextInt();

                    dao.checkEmployee(checkId);
                    break;

                case 4:
                    System.out.print("Enter Employee ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Salary: ");
                    double salary = sc.nextDouble();

                    dao.updateSalary(updateId, salary);
                    break;

                case 5:
                    System.out.print("Enter Employee ID to Delete: ");
                    int deleteId = sc.nextInt();

                    dao.deleteEmployee(deleteId);
                    break;

                case 6:
                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    dao.displayByDepartment(department);
                    break;

                case 7:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double empSalary = sc.nextDouble();

                    Employee e = new Employee(id, name, dept, empSalary);

                    dao.insertEmployee(e);
                    break;

                case 8:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}
