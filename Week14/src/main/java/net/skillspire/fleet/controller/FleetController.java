package net.skillspire.fleet.controller;

import net.skillspire.fleet.model.FleetSummary;
import net.skillspire.fleet.service.VehicleService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// TODO 3b done. A second controller in the controller package. Component scanning finds it, as on Monday,
// and Spring passes in the same VehicleService object the VehicleController gets.
// @RequestMapping("/fleet") is the start of every URL in this controller, as "/vehicles" is in VehicleController.
@RestController
@RequestMapping("/fleet")
public class FleetController {
    private final VehicleService service;

    public FleetController(VehicleService service) {
        this.service = service;
    }

    @GetMapping("/summary")
    public FleetSummary getSummary() {
        System.out.println("GET /fleet/summary -> FleetController.getSummary");
        return service.summary();
    }
}
