package com.api.controller;

import com.api.dto.RoleResponse;
import com.api.dto.UserResponse;
import com.api.entities.PostRoleDAO;
import com.api.service.RoleService;
import com.api.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.http.MediaType;
import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

	@Autowired
	private RoleService roleService;

	@GetMapping
	public ResponseEntity<List<RoleResponse>> getAllRoles() {
		List<RoleResponse> roles = roleService.getAllRoles();
		return ResponseEntity.ok(roles);
	}

	@GetMapping("/{id}")
	public ResponseEntity<RoleResponse> getRole(@PathVariable("id") Integer id) {
		return ResponseEntity.ok(roleService.getRoleById(id));
	}

	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<RoleResponse> createRole(@ModelAttribute PostRoleDAO roleDAO) {
		return ResponseEntity.ok(roleService.addRole(roleDAO));
	}

	@PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<RoleResponse> updateRole(@PathVariable("id") Integer id,
			@ModelAttribute PostRoleDAO roleDAO) {

		RoleResponse response = roleService.updateRole(id, roleDAO);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteRole(@PathVariable("id") Integer id) { 
	    roleService.deleteRole(id);
	    return ResponseEntity.ok().build();
	}
}
