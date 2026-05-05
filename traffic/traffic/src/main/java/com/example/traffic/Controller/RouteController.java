package com.example.traffic.Controller;

import com.example.traffic.Entity.Route;
import com.example.traffic.Service.RouteService;
import com.example.traffic.dto.RouteRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/routes")
@CrossOrigin
public class RouteController {
    private final RouteService service;

    public RouteController(RouteService service) {
        this.service = service;
    }

    @PostMapping
    public Route create(@RequestBody RouteRequest req) {

        Route route = new Route();
        route.setUserId(req.getUserId());
        route.setSourceAddress(req.getSourceAddress());
        route.setDestinationAddress(req.getDestinationAddress());
        route.setSuggestion(req.getSuggestion());

        return service.createRoute(route);
    }

    @GetMapping
    public List<Route> getAll() {
        return service.getAllRoutes();
    }

    @GetMapping("/user/{userId}")
    public Object getRoutesByUser(@PathVariable Long userId) {
        return service.getRoutesByUser(userId);
    }

    @DeleteMapping("/{routeId}")
    public String deleteRoute(@PathVariable Long routeId) {
        return service.deleteRoute(routeId);
    }
}
