package ricciliao.fsp;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component("fspApplicationRunner")
public class FspApplicationRunner implements ApplicationRunner {

    @Override
    public void run(ApplicationArguments args) {
        //do something...
    }

}
