package dao;
import java.sql.Connection;
import java.sql.DriverManager;
public class DBConnection { 
	private static final String URL =
            "jdbc:mysql://localhost:3306/cab_booking";
    private static final String USER = "root";
    private static final String PASSWORD = "Priya@2027";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            System.out.println("DB Connection Failed!");
            e.printStackTrace();
            return null;
        }
    }
}
