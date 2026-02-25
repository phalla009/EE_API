package com.api.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	@GetMapping("/")
	public String home(Model model) {
		model.addAttribute("content", "login");
		return "login";
	}
	@GetMapping("/index")
	public String index(Model model) {
		model.addAttribute("content", "dashboard");
		return "index";
	}

	@GetMapping("/category")
	public String showCategory(Model model) {
		model.addAttribute("content", "category");
		return "category";
	}

	@GetMapping("/addcategory")
	public String addCategory(Model model) {
		model.addAttribute("content", "addcategory");
		return "add_category";
	}

	@GetMapping("/product")
	public String showProduct(Model model) {
		model.addAttribute("content", "product");
		return "product";
	}

	@GetMapping("/user")
	public String showUser(Model model) {
		model.addAttribute("content", "user");
		return "user";
	}
	@GetMapping("/role")
	public String showRole(Model model) {
		model.addAttribute("content", "role");
		return "role";
	}
	
	
}
