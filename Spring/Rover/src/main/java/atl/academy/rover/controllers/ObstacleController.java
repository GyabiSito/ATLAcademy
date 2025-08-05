package atl.academy.rover.controllers;

import atl.academy.rover.dto.RoverDto;
import atl.academy.rover.models.Obstacle;
import atl.academy.rover.services.ObstacleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class ObstacleController {

    @Autowired
    private ObstacleService service;


    @PostMapping("/api/obstacle/")
    public void create(@RequestBody Obstacle obstacle) {
        System.out.println(obstacle);
    }

    @GetMapping("api/obstacle/")
    public List<Obstacle> findAll() {
        return service.findAll();
    }

}
