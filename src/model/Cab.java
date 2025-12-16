package model;

public class Cab { 
	private int cabId;
    private String driverName;
    private String status;
    private String location;

    public Cab(int cabId, String driverName, String status, String location) {
        this.cabId = cabId;
        this.driverName = driverName;
        this.status = status;
        this.location = location;
    }

    public int getCabId() {
        return cabId;
    }

    public String getDriverName() {
        return driverName;
    }

    public String getStatus() {
        return status;
    }

    public String getLocation() {
        return location;
    }

    public void setStatus(String status) {
        this.status = status;
    }
	

}
