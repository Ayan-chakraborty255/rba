package com.example.rba.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.rba.model.User;
import com.example.rba.repository.UserRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class UserController {
	private final UserRepository userRepo;
	
	
	@GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/signup")
    public String signupPage() {
        return "signup";
    }
	
	
	
	 @PostMapping("/signup")
	 public String signunprocess(@RequestParam String name,
	            @RequestParam String email,
	            @RequestParam String password,
	            ModelMap model) {
		 
		 User user = new User();
	        user.setName(name);
	        user.setEmail(email);
	        user.setPassword(password);
	        user.setRole("customer");
	        userRepo.save(user);
	        model.put("msg", "Registration successful");
	        return "login";
	 }
	 @PostMapping("/login")
	    public String loginprocess(
	            @RequestParam String email,
	            @RequestParam String password,
	            HttpSession session,
	            ModelMap model) {

	        User user = userRepo.findByEmailAndPassword(email, password);

	        if (user == null) {
	            model.put("msg", "Invalid credentials");
	            return "login";
	        }

	        session.setAttribute("email", user.getEmail());
	        session.setAttribute("role", user.getRole());

	        if (user.getRole().equals("customer")) {
	            return "customer";
	        } else {
	            return "admin";
	        }
	    }
	 @GetMapping("/logout")
	    public String logout(HttpServletRequest request) {
	        request.getSession().invalidate();
	        return "login";
	    }

	 
}
