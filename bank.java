import java.sql.*;

public class bank {


    static final String URL = "jdbc:mysql://localhost:3306/bank";
    static final String USER = "root";
    static final String PASSWORD = "1234";


    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }


    public static void addUser(String name, int age, String adhar, String pan) {
        try (Connection con = getConnection()) {
            String sql = "INSERT INTO user(name, age, adhar, pan) VALUES (?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, adhar);
            ps.setString(4, pan);
            ps.executeUpdate();
            System.out.println("User added successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static void addAccount(String accNo, double balance,
                                  String ifsc, String branch) {
        try (Connection con = getConnection()) {
            String sql =
                    "INSERT INTO account(account_number, balance, ifsc_code, branch) VALUES (?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, accNo);
            ps.setDouble(2, balance);
            ps.setString(3, ifsc);
            ps.setString(4, branch);
            ps.executeUpdate();
            System.out.println("Account created successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static void deposit(String accNo, double amount) {
        try (Connection con = getConnection()) {
            String sql =
                    "UPDATE account SET balance = balance + ? WHERE account_number = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, amount);
            ps.setString(2, accNo);
            ps.executeUpdate();
            System.out.println("Deposit successful");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static void withdraw(String accNo, double amount) {
        try (Connection con = getConnection()) {
            String sql =
                    "UPDATE account SET balance = balance - ? WHERE account_number = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, amount);
            ps.setString(2, accNo);
            ps.executeUpdate();
            System.out.println("Withdrawal successful");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static void viewAccounts() {
        try (Connection con = getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM account");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("account_number") + " " +
                                rs.getDouble("balance") + " " +
                                rs.getString("ifsc_code") + " " +
                                rs.getString("branch")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static void addEmployee(int empId, String empName) {
        try (Connection con = getConnection()) {
            String sql =
                    "INSERT INTO bank_employee(empid, empname) VALUES (?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, empId);
            ps.setString(2, empName);
            ps.executeUpdate();
            System.out.println("Employee added successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static void viewEmployees() {
        try (Connection con = getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM bank_employee");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("empid") + " " +
                                rs.getString("empname")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static void main(String[] args) {


        addUser("Rahul", 24, "123456789012", "ABCDE1234F");



        addAccount("ACC1001", 50000, "SBIN000123", "Mumbai");
        deposit("ACC1001", 10000);
        withdraw("ACC1001", 5000);
        viewAccounts();


        addEmployee(102, "amit sharma");
        viewEmployees();
    }
}
