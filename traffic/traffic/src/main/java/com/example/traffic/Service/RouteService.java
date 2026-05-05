package com.example.traffic.Service;

import com.example.traffic.Entity.Route;
import com.example.traffic.Repository.RouteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RouteService {
    private final RouteRepository repo;

    public RouteService(RouteRepository repo) {
        this.repo = repo;
    }
    public Route createRoute(Route route) {

        if (route.getSourceAddress() == null || route.getDestinationAddress() == null) {
            throw new RuntimeException("Source or Destination cannot be empty");
        }
        if (route.getSourceAddress().equals(route.getDestinationAddress())) {
            throw new RuntimeException("Source and Destination cannot be same");
        }
        if (route.getSuggestion() == null) {
            route.setSuggestion("Use alternate route due to traffic");
        }

        return repo.save(route);
    }

    public List<Route> getAllRoutes() {
        return repo.findAll();
    }

    public List<Route> getRoutesByUser(Long userId) {
        return repo.findAll()
                .stream()
                .filter(r -> r.getUserId().equals(userId))
                .toList();
    }

    public String deleteRoute(Long routeId) {
        repo.deleteById(routeId);
        return "Route deleted successfully";
    }
}
