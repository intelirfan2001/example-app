package com.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {
	
	
	@GetMapping("/message")
	public String getmsg() {

		return "Hello World";
	}
	@GetMapping("/details")
	public String getdetails() {

		return "Return details Sucussfully";
	}
	@PostMapping()
	public static void test1(){
		return;

	}
	//i have create new branch for coding

	//tgis is the branch for new 2nd changes

}
