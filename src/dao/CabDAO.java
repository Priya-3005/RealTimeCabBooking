package dao;
import model.Cab; 
import java.sql.*;
import java.util.ArrayList;
import java.util.List; 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
//import dao.DBConnection; 
//import java.sql.Connection;
public class CabDAO { 
	private Connection connection; 
	public CabDAO() {
	    this.connection = DBConnection.getConnection();
	}
	public List<Cab> getAvailableCabs() {
        List<Cab> cabs = new ArrayList<>();

        String query = "SELECT * FROM cabs WHERE status='AVAILABLE'";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                Cab cab = new Cab(
                        rs.getInt("cab_id"),
                        rs.getString("driver_name"),
                        rs.getString("status"),
                        rs.getString("location")
                );
                cabs.add(cab);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return cabs;
    }

    public void updateCabStatus(int cabId, String status) {
        String query = "UPDATE cabs SET status=? WHERE cab_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, status);
            ps.setInt(2, cabId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    } 
    public void updateCabLocation(int cabId, String location) {

        String sql = "UPDATE cabs SET location = ? WHERE cab_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, location);
            ps.setInt(2, cabId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
