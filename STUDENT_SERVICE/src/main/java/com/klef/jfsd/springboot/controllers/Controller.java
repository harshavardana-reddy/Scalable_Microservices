package com.klef.jfsd.springboot.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@org.springframework.stereotype.Controller
@RequestMapping("student")
public class Controller {
	@GetMapping("/") 
	public String home() {
		return "index";
	}
}
