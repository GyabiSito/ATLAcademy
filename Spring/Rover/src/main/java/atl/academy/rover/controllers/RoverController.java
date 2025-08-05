package atl.academy.rover.controllers;

import atl.academy.rover.dto.CommandDto;
import atl.academy.rover.dto.RoverDto;
import atl.academy.rover.models.Rover;
import atl.academy.rover.services.RoverService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
public class RoverController {


    private final RoverService roverService;

    public RoverController(RoverService roverService) {
        this.roverService = roverService;
    }

    @GetMapping("/api/rover/")
    public Rover getRover() {
        return roverService.getRover();
    }

    @PostMapping("/api/rover/")
    public void create(@RequestBody RoverDto rover) {
        System.out.println(rover);
    }

    @PostMapping("/api/rover/command/")
    public void sendCommands(@RequestBody CommandDto commands) {
        System.out.println(commands);

        for (String command: commands.getCommandList()) {
            roverService.sendCommand(command);
            System.out.println(command);
        }
    }
}
