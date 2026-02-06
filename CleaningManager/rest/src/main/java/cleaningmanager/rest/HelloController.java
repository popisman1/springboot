package cleaningmanager.rest;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Kacper
 */
@RestController
@RequestMapping("/api")
public class HelloController {
    
    @GetMapping("/")
    public String rootEndPoint(){
        return "This is the root end-point of /api/";
    }
    
    @GetMapping("/say")
    public String sayHello() {
        return "Hello, World!";
    }
    
    @GetMapping("/say/{inputName}")
    public String sayHelloToCaller(@PathVariable(name="inputName")String name){
        return "Hello, " + name + "!";
    }
    
    @GetMapping("/say/greeting")
    public Map<String, String> sayHelloToCallerWithMap(){
        return Map.of("message", "Hello, stranger!");
    }
    
    @GetMapping("/say/greetingmessage")
    public Message sayHelloToCallerWithMessage(){
        return new Message("Hello, stranger in message");
    }
    
    public record Message(String message){
        
    }
}
