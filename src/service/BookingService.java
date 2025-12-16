package service;

import java.util.HashMap;
import java.util.Map;

import dao.BookingDAO;
import model.Booking;
public class BookingService { 
	private BookingDAO bookingDAO = new BookingDAO(); 
	private static final Map<String, Integer> distanceMap = new HashMap<>();

	static {
	    distanceMap.put("Anna Nagar-T Nagar", 8);
	    distanceMap.put("T Nagar-Anna Nagar", 8);

	    distanceMap.put("Anna Nagar-Velachery", 12);
	    distanceMap.put("Velachery-Anna Nagar", 12);

	    distanceMap.put("T Nagar-Velachery", 10);
	    distanceMap.put("Velachery-T Nagar", 10);
	}

    public void createBooking(Booking booking) {
        bookingDAO.saveBooking(booking);
    } 
    public double calculateFare(String pickup, String drop) {

        int baseFare = 50;        // fixed starting fare
        int ratePerKm = 12;       // cost per km

        String key = pickup + "-" + drop;
        int distance = distanceMap.getOrDefault(key, 5); // default 5 km

        return baseFare + (distance * ratePerKm);
    }

//    public double calculateFare() {
//        return 150.0; // fixed fare for now
//    }
}
