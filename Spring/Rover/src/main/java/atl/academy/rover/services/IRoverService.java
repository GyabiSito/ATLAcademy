package atl.academy.rover.services;

import atl.academy.rover.models.Rover;

public interface IRoverService {
    public Rover getRover();

    void sendCommand(String command);

}
