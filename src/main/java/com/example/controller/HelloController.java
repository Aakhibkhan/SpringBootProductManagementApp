package com.example.controller;

import java.util.Arrays;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;



@Controller
public class HelloController {
	
//	@GetMapping("/")
//	public ModelAndView welcome()
//	{
//		ModelAndView mav = new ModelAndView();
//		mav.addObject("msg", "Welcome to Aakhib");  //for send data usnig key to jsp & Thymeleaf
//		mav.setViewName("welcome");  // for view data from html(Thymeleaf) & jsp file
//		return mav;
//	}
	
//	@GetMapping("/")
//	public String welcome(Model model)
//	{
//		model.addAttribute("msg", Arrays.asList("Aakhib", "Rihan", "Orhan"));
//		return "welcome";
//	}
	
	@GetMapping("/greet")
	public String greet(Model model)
	{
		model.addAttribute("msg", "Good Night");
		return"welcome";
	}

}
