package atl.academy.rover.dto;

import lombok.Data;
import org.springframework.web.bind.annotation.CrossOrigin;

@Data
@CrossOrigin(origins = "*")
public class ObstacleDto {
    private int x;
    private int y;
}
