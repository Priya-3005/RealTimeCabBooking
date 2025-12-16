package view;
import java.util.Scanner;
public class BookingView { 
	private Scanner sc = new Scanner(System.in);

    public String getPickup() {
        System.out.print("Enter pickup location: ");
        return sc.nextLine();
    }

    public String getDrop() {
        System.out.print("Enter drop location: ");
        return sc.nextLine();
    }

    public void showBookingSuccess(double fare) {
        System.out.println("Booking successful!");
        System.out.println("Fare: Rs." + fare);
    }
}
