package view;
import model.Cab;
import java.util.List;
public class CabView { 
	public void showCabs(List<Cab> cabs) {
        if (cabs.isEmpty()) {
            System.out.println("No cabs available.");
            return;
        }

        for (Cab cab : cabs) {
            System.out.println("Cab ID: " + cab.getCabId()
                    + " | Driver: " + cab.getDriverName()
                    + " | Location: " + cab.getLocation());
        }
    }
}
