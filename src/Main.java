import controller.BookingController; 


//import dao.DBConnection;
//import java.sql.Connection;


import controller.CabController;
import service.BookingService;
import service.CabService;
import view.BookingView;
import view.CabView;

import java.util.Scanner;
public class Main {

	public static void main(String[] args) { 
		
//		Connection con = DBConnection.getConnection();
//		if (con != null) {
//		    System.out.println("✅ Database connected successfully!");
//		}
		// TODO Auto-generated method stub 
		CabService cabService = new CabService();
        BookingService bookingService = new BookingService();

        CabView cabView = new CabView();
        BookingView bookingView = new BookingView();

        CabController cabController =
                new CabController(cabService, cabView);

        BookingController bookingController =
                new BookingController(bookingService, cabService, bookingView);

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. View Cabs\n2. Book Cab\n3. Exit");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> cabController.showAvailableCabs();
                case 2 -> bookingController.bookCab();
                case 3 -> System.out.println("Exiting...");
            }
        } while (choice != 3);
    }
	

}
