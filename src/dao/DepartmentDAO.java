package dao;

import db.DBConnection;
import java.sql.*;

public class DepartmentDAO {

    public void addDepartment(String name) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement("INSERT INTO department(dept_name) VALUES(?)");
            ps.setString(1, name);
            ps.executeUpdate();
            System.out.println("Department Added Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewDepartments() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM department");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("dept_id") + " - " + rs.getString("dept_name")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateDepartment(int id, String name) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement("UPDATE department SET dept_name=? WHERE dept_id=?");
            ps.setString(1, name);
            ps.setInt(2, id);
            ps.executeUpdate();
            System.out.println("Department Updated");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteDepartment(int id) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement("DELETE FROM department WHERE dept_id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Department Deleted");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}