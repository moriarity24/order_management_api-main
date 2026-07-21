package order_management_api.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class HelloController {
    @GetMapping("/hi")
    public String hello(){
        return "Hello Spring Boot";
    }
   /*  @GetMapping("/hi")
    public String hellow(){
        return "Hello I am a duplicate";
    }*/
    
}
