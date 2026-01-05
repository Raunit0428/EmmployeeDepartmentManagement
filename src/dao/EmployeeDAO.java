package dao;

import db.DBConnection;
import java.sql.*;

public class EmployeeDAO {

    public void addEmployee(String name, double salary, int deptId) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO employee(emp_name, salary, dept_id) VALUES(?,?,?)"
            );
            ps.setString(1, name);
            ps.setDouble(2, salary);
            ps.setInt(3, deptId);
            ps.executeUpdate();
            System.out.println("Employee Added");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewEmployees() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(
                    "SELECT e.emp_id, e.emp_name, e.salary, d.dept_name " +
                            "FROM employee e JOIN department d ON e.dept_id=d.dept_id"
            );

            while (rs.next()) {
                System.out.println(
                        rs.getInt(1) + " | " +
                                rs.getString(2) + " | " +
                                rs.getDouble(3) + " | " +
                                rs.getString(4)
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void searchEmployee(int id) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement("SELECT * FROM employee WHERE emp_id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(
                        rs.getInt("emp_id") + " " +
                                rs.getString("emp_name") + " " +
                                rs.getDouble("salary")
                );
            } else {
                System.out.println("Employee Not Found");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateEmployee(int id, double salary) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement("UPDATE employee SET salary=? WHERE emp_id=?");
            ps.setDouble(1, salary);
            ps.setInt(2, id);
            ps.executeUpdate();
            System.out.println("Employee Updated");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteEmployee(int id) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement("DELETE FROM employee WHERE emp_id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Employee Deleted");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}