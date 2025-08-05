package atl.academy.rover.dto;

import lombok.Data;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@CrossOrigin(origins = "*")
@Data
public class CommandDto {
    List<String> commandList;
}
