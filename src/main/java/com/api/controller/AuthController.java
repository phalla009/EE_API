package com.api.controller;

import com.api.dto.LoginRequest;
import com.api.entities.User;
import com.api.repo.UserRepo;
import com.api.security.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final JwtUtil jwtUtil;
	private final UserRepo userRepo;

	public AuthController(JwtUtil jwtUtil, UserRepo userRepo) {
		this.jwtUtil = jwtUtil;
		this.userRepo = userRepo;
	}

	@PostMapping(value = "/login", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> login(@ModelAttribute LoginRequest loginReq) {
		String username = loginReq.getUsername();
		String password = loginReq.getPassword();
		if (username == null || password == null) {
			return ResponseEntity.badRequest().body("Username and password required");
		}
		Optional<User> userOpt = userRepo.findByUsername(username);

		if (userOpt.isPresent()) {
			User user = userOpt.get();
			if (user.getPassword().equals(password)) {
				String token = jwtUtil.generateToken(user.getUsername(), List.of(user.getRole()));
				return ResponseEntity.ok(Map.of("token", token));
			}
		}
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials provided.");
	}
	@GetMapping("/profile")
	public ResponseEntity<?> profile(@RequestHeader("Authorization") String authHeader) {
		if (authHeader != null && authHeader.startsWith("Bearer ")) {
			String token = authHeader.substring(7);
			if (jwtUtil.validateJwtToken(token)) {
				Map<String, String> data = new HashMap<>();
				data.put("username", jwtUtil.getUsernameFromJwt(token));
				return ResponseEntity.ok(data);
			}
		}
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
	}
}