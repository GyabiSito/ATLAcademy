package atl.academy.rover.services;

import atl.academy.rover.models.Obstacle;
import atl.academy.rover.repository.ObstacleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ObstacleService implements IObstacleService {

    @Autowired
    private ObstacleRepository repository;
    @Override
    public List<Obstacle> findAll() {
        return repository.findAll();
    }
}