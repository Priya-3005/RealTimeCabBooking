package controller;
import model.Booking; 
import service.RideTask;

import model.Cab;
import service.BookingService;
import service.CabService;
import view.BookingView;

import java.util.List;
import java.util.Random;

public class BookingController { 
	private BookingService bookingService;
    private CabService cabService;
    private BookingView view;

    public BookingController(BookingService bs, CabService cs, BookingView view) {
        this.bookingService = bs;
        this.cabService = cs;
        this.view = view;
    }

    public void bookCab() { 
//    	List<Cab> cabs = cabService.getAvailableCabs();
//
//        if (cabs.isEmpty()) {
//            System.out.println("No cabs available!");
//            return;
//        }
//
//        Cab cab = cabs.get(0); 
    	String pickup = view.getPickup();
        String drop = view.getDrop();

        Cab cab = cabService.findNearestCab(pickup);

        if (cab == null) {
            System.out.println("No cabs available nearby!");
            return;
        }


        cabService.markCabBusy(cab.getCabId());

        
//        double fare = bookingService.calculateFare();
        double fare = bookingService.calculateFare(pickup, drop);
        

        Booking booking = new Booking(
                new Random().nextInt(1000),
                cab.getCabId(),
                pickup,
                drop,
                fare
        );

        bookingService.createBooking(booking);
        view.showBookingSuccess(fare);

        // Start ride in a new thread
        Thread rideThread = new Thread(
                new RideTask(cab.getCabId(),drop, cabService)
        );
        rideThread.start(); 
    }
//        List<Cab> cabs = cabService.getAvailableCabs();
//
//        if (cabs.isEmpty()) {
//            System.out.println("No cabs available!");
//            return;
//        }
//
//        Cab cab = cabs.get(0); // assign first available cab
//        cabService.markCabBusy(cab.getCabId());
//
//        String pickup = view.getPickup();
//        String drop = view.getDrop();
//        double fare = bookingService.calculateFare();
//
//        Booking booking = new Booking(
//                new Random().nextInt(1000),
//                cab.getCabId(),
//                pickup,
//                drop,
//                fare
//        );
//
//        bookingService.createBooking(booking);
//        view.showBookingSuccess(fare);

//        cabService.markCabAvailable(cab.getCabId());
    
}
