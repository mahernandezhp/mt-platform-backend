package com.mueblestanquian.backend;

import java.time.Instant;
import java.util.Map;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class HelloController {

  @GetMapping("/hello")
  public Map<String, Object> hello(@RequestParam(defaultValue = "world") String name) {
    return Map.of(
      "message", "Hola Natalia% " + name + " 👋",
      "timestamp", Instant.now().toString()
    );
  }

  @PostMapping("/echo")
  public Map<String, Object> echo(@RequestBody Map<String, Object> body) {
    return Map.of(
      "received", body,
      "ok", true,
      "timestamp", Instant.now().toString()
    );
  }
}
