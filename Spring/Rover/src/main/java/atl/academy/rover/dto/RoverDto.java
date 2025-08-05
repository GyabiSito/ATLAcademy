package atl.academy.rover.dto;

import atl.academy.rover.models.Direction;
import lombok.Data;
import org.springframework.web.bind.annotation.CrossOrigin;

@Data
@CrossOrigin(origins = "*")
public class RoverDto {
    private int x;
    private int y;
    private Direction direction;
}
