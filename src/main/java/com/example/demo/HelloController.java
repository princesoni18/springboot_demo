package com.example.demo;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/")
    public Map<String, Object> getServerStatus(@RequestParam Map<String, String> params) {
        return Map.of("message", "server running", "user input", params);
    }

    @PostMapping("/")
    public Map<String, Object> postServerStatus(@RequestBody Map<String, Object> body) {
        return Map.of("message", "POST request received", "user input", body);
    }

    @PutMapping("/")
    public Map<String, Object> putServerStatus(@RequestBody Map<String, Object> body) {
        return Map.of("message", "PUT request received", "user input", body);
    }

    @PatchMapping("/")
    public Map<String, Object> patchServerStatus(@RequestBody Map<String, Object> body) {
        return Map.of("message", "PATCH request received", "user input", body);
    }

    @DeleteMapping("/")
    public Map<String, Object> deleteServerStatus(@RequestParam Map<String, String> params) {
        return Map.of("message", "DELETE request received", "user input", params);
    }
}
