package service;

public class RideTask implements Runnable { 
	private int cabId;
	private String dropLocation;
    private CabService cabService;

    public RideTask(int cabId,String dropLocation, CabService cabService) {
        this.cabId = cabId; 
        this.dropLocation = dropLocation;
        this.cabService = cabService;
    } 
    @Override
    public void run() {
        try {
            System.out.println("🚕 Cab " + cabId + " ride started...");
            Thread.sleep(5000); // simulate 5 seconds ride
            cabService.updateCabLocation(cabId, dropLocation);
            cabService.markCabAvailable(cabId);
            System.out.println("✅ Cab " + cabId + " ride completed.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
