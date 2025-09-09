package com.example.demo;

import com.google.gson.Gson;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
  private final Gson gson = new Gson();

  @GetMapping("/hello")
  public String hello() {
    // show a dependency at work (Gson)
    Map<String, Object> payload = Map.of(
        "message", "Hello from Maven on WSL 👋",
        "runningIn", "WSL",
        "status", "ok");
    return gson.toJson(payload);
  }
}
