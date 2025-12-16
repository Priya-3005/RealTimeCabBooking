package service;
import dao.CabDAO;
import model.Cab;
import java.util.List; 
import java.util.Map;
import java.util.HashMap;
public class CabService { 
	private CabDAO cabDAO = new CabDAO();
	
	private static final Map<String, Integer> locationDistanceMap = new HashMap<>();

	static {
	    locationDistanceMap.put("Anna Nagar-T Nagar", 8);
	    locationDistanceMap.put("T Nagar-Anna Nagar", 8);

	    locationDistanceMap.put("Anna Nagar-Velachery", 12);
	    locationDistanceMap.put("Velachery-Anna Nagar", 12);

	    locationDistanceMap.put("T Nagar-Velachery", 10);
	    locationDistanceMap.put("Velachery-T Nagar", 10);
	} 
	public Cab findNearestCab(String pickupLocation) {

	    List<Cab> availableCabs = cabDAO.getAvailableCabs();

	    Cab nearestCab = null;
	    int minDistance = Integer.MAX_VALUE;

	    for (Cab cab : availableCabs) {
	        String key = cab.getLocation() + "-" + pickupLocation;
	        int distance = locationDistanceMap.getOrDefault(key, 5);

	        if (distance < minDistance) {
	            minDistance = distance;
	            nearestCab = cab;
	        }
	    }
	    return nearestCab;
	}
	public void updateCabLocation(int cabId, String newLocation) {
	    cabDAO.updateCabLocation(cabId, newLocation);
	}
	
	
//	private CabDAO cabDAO = new CabDAO();

    public List<Cab> getAvailableCabs() {
        return cabDAO.getAvailableCabs();
    }

    public void markCabBusy(int cabId) {
        cabDAO.updateCabStatus(cabId, "BUSY");
    }

    public void markCabAvailable(int cabId) {
        cabDAO.updateCabStatus(cabId, "AVAILABLE");
    }
}
