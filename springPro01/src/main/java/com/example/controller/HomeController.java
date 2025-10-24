package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


public class HomeController {
	@GetMapping("/home")
	public void home() {
	}
}
