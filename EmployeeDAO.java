import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class EmployeeDAO {

    HashMap<Integer, Employee> employees = new HashMap<>();

    // RETRIEVE employees from MySQL
    public void loadEmployees() {

        String query = "SELECT * FROM employees";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            employees.clear();

            while (rs.next()) {

                Employee e = new Employee(
                    rs.getInt("employee_id"),
                    rs.getString("employee_name"),
                    rs.getString("department"),
                    rs.getDouble("salary")
                );

                employees.put(e.getEmployeeId(), e);
            }

            System.out.println("Employees loaded successfully!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // DISPLAY all employees using entrySet()
    public void displayEmployees() {

        System.out.println("\nID | Name | Department | Salary");

        for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {

            System.out.print("Key: " + entry.getKey() + " | ");
            entry.getValue().display();
        }
    }

    // SEARCH employee using get()
    public void searchEmployee(int id) {

        Employee e = employees.get(id);

        if (e != null) {
            System.out.println("\nEmployee Found:");
            e.display();
        } else {
            System.out.println("Employee not found.");
        }
    }

    // CHECK employee ID using containsKey()
    public void checkEmployee(int id) {

        if (employees.containsKey(id)) {
            System.out.println("Employee ID exists.");
        } else {
            System.out.println("Employee ID does not exist.");
        }
    }

    // UPDATE salary in MySQL and HashMap
    public void updateSalary(int id, double salary) {

        String query = "UPDATE employees SET salary = ? WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                Employee e = employees.get(id);

                if (e != null) {
                    e.setSalary(salary);
                }

                System.out.println("Salary updated successfully!");

            } else {
                System.out.println("Employee not found in database.");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // DELETE employee from MySQL and HashMap
    public void deleteEmployee(int id) {

        String query = "DELETE FROM employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                employees.remove(id);

                System.out.println("Employee deleted successfully!");

            } else {
                System.out.println("Employee not found in database.");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // DISPLAY employees by department
    public void displayByDepartment(String department) {

        boolean found = false;

        for (Employee e : employees.values()) {

            if (e.getDepartment().equalsIgnoreCase(department)) {

                e.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found in this department.");
        }
    }

    // INSERT employee into MySQL and HashMap
    public void insertEmployee(Employee e) {

        String query = "INSERT INTO employees VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setString(3, e.getDepartment());
            ps.setDouble(4, e.getSalary());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                employees.put(e.getEmployeeId(), e);

                System.out.println("Employee inserted successfully!");
            }

        } catch (Exception ex) {
            System.out.println(ex);
        }
    }
}