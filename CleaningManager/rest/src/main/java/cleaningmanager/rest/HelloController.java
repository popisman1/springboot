package cleaningmanager.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author awi
 */
@RestController
public class HelloController {
    
    @GetMapping("/hello")
    public String hello() {
        return "Hello world - I'm alive";
    }
}
