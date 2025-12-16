package dao;
import model.Booking;
import java.sql.Connection;
import java.sql.PreparedStatement;
public class BookingDAO { 
	public void saveBooking(Booking booking) {
        String query =
                "INSERT INTO bookings VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, booking.getBookingId());
            ps.setInt(2, booking.getCabId());
            ps.setString(3, booking.getPickup());
            ps.setString(4, booking.getDrop());
            ps.setDouble(5, booking.getFare());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
