import dao.DepartmentDAO;
import dao.EmployeeDAO;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DepartmentDAO deptDao = new DepartmentDAO();
        EmployeeDAO empDao = new EmployeeDAO();

        while (true) {
            System.out.println("\n1 Add Dept");
            System.out.println("2 View Dept");
            System.out.println("3 Update Dept");
            System.out.println("4 Delete Dept");
            System.out.println("5 Add Emp");
            System.out.println("6 View Emp");
            System.out.println("7 Search Emp");
            System.out.println("8 Update Emp");
            System.out.println("9 Delete Emp");
            System.out.println("0 Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Dept Name: ");
                    deptDao.addDepartment(sc.next());
                }
                case 2 -> deptDao.viewDepartments();
                case 3 -> {
                    System.out.print("Dept ID: ");
                    int id = sc.nextInt();
                    System.out.print("New Name: ");
                    deptDao.updateDepartment(id, sc.next());
                }
                case 4 -> {
                    System.out.print("Dept ID: ");
                    deptDao.deleteDepartment(sc.nextInt());
                }
                case 5 -> {
                    System.out.print("Name Salary DeptId: ");
                    empDao.addEmployee(sc.next(), sc.nextDouble(), sc.nextInt());
                }
                case 6 -> empDao.viewEmployees();
                case 7 -> {
                    System.out.print("Emp ID: ");
                    empDao.searchEmployee(sc.nextInt());
                }
                case 8 -> {
                    System.out.print("Emp ID & Salary: ");
                    empDao.updateEmployee(sc.nextInt(), sc.nextDouble());
                }
                case 9 -> {
                    System.out.print("Emp ID: ");
                    empDao.deleteEmployee(sc.nextInt());
                }
                case 0 -> System.exit(0);
            }
        }
    }
}