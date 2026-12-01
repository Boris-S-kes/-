import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.web.server.LocalServerPort;


@SpringBootTest(webEnvironment = webEnvironment.RANDOM_PORT)
public class AvatarTest {


    @LocalServerPort
    private int port;




}
