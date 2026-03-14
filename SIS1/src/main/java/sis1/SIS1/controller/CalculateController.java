package sis1.SIS1.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class CalculateController {

    @GetMapping("/info")
    public Map<String, String> info() {
        return Map.of(
                "student:","Argynbekuly",
                "year","2005"
        );
    }
    @PostMapping("/calculate/add")
    public int add(@RequestParam int x, @RequestParam int y) {
        return x + y;
    }

    @PostMapping("/calculate/sub")
    public int sub(@RequestParam int x, @RequestParam int y) {
        return x - y;
    }
    @PostMapping("/calculate/mul")
    public int mul(@RequestParam int x, @RequestParam int y) {
        return x * y;
    }
    @PostMapping("/calculate/div")
    public int div(@RequestParam int x, @RequestParam int y) {
        return x / y;
    }


}
