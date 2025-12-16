package controller;
import service.CabService;
import view.CabView;
public class CabController { 
	private CabService service;
    private CabView view;

    public CabController(CabService service, CabView view) {
        this.service = service;
        this.view = view;
    }

    public void showAvailableCabs() {
        view.showCabs(service.getAvailableCabs());
    }
}
