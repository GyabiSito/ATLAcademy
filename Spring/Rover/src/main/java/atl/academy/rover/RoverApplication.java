package atl.academy.rover;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.CrossOrigin;

@SpringBootApplication
@CrossOrigin(origins = "*")
public class RoverApplication {

    @CrossOrigin(origins = "*")
    public static void main(String[] args) {
        SpringApplication.run(RoverApplication.class, args);
    }

}
