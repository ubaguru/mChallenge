package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.form.LikeForm;

@Controller
public class RevController {
	
	@GetMapping("/rev")
	public String showForm(Model model) {
		model.addAttribute("likeForm", new LikeForm());
		return "rv-form";
	}
	
	@PostMapping("/rv-cf2")
	public String confirm(@ModelAttribute LikeForm form, Model model) {
		System.out.println(form);
		
		model.addAttribute("reservation", form);
		
		return "rv-cf2";
	}
}
