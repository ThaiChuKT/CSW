package ws;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.jws.WebMethod;
import javax.jws.WebService;

@WebService
public class EmployeeService {
    @WebMethod
    public List<Employee> getEmployee(int id) {
        List<Employee> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection()) {
            String query = "SELECT * FROM employees WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                list.add(new Employee(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("salary")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @WebMethod
    public String addEmployee(Employee emp) {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "INSERT INTO employees (name, salary) VALUES (?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, emp.getName());
            stmt.setDouble(2, emp.getSalary());
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                return "Employee added successfully";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "Failed to add employee";
    }

    @WebMethod
    public String updateEmployee(Employee emp) {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "UPDATE employees SET name = ?, salary = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, emp.getName());
            stmt.setDouble(2, emp.getSalary());
            stmt.setInt(3, emp.getId());
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                return "Employee updated successfully";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "Failed to update employee";
    }
}
