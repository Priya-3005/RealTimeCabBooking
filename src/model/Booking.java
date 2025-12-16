package model;

public class Booking { 
	private int bookingId;
    private int cabId;
    private String pickup;
    private String drop;
    private double fare;

    public Booking(int bookingId, int cabId, String pickup, String drop, double fare) {
        this.bookingId = bookingId;
        this.cabId = cabId;
        this.pickup = pickup;
        this.drop = drop;
        this.fare = fare;
    }

    public int getBookingId() {
        return bookingId;
    }

    public int getCabId() {
        return cabId;
    }

    public String getPickup() {
        return pickup;
    }

    public String getDrop() {
        return drop;
    }

    public double getFare() {
        return fare;
    }
}
