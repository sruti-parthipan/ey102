package com.ey.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
@GetMapping
public String home() {
	return "Welcome  Spring home";
}
@GetMapping("/home")
public String home1() {
	return "Welcome  Spring home (/home)";
}
}
