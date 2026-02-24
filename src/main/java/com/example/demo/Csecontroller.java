
package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

//import org.springframework.bind.annotation.GetMapping
@RestController
public class Csecontroller {
  @GetMapping("/home")
  public String disk() {
	  return "welcome";
  }
  @GetMapping("/cse")
  public String disk2() {
	  return "welcome to";
  }
}