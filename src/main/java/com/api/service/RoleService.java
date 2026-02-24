package com.api.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.dto.RoleResponse;
import com.api.entities.PostRoleDAO;
import com.api.entities.Role;
import com.api.exception.ResourceNotFoundException;
import com.api.repo.RoleRepo;

@Service
public class RoleService {

	@Autowired
	private RoleRepo roleRepo;

	// Get all roles as RoleResponse
	public List<RoleResponse> getAllRoles() {
		return roleRepo.findAll().stream().map(RoleResponse::new).toList();
	}

	// Get role by ID
	public RoleResponse getRoleById(Integer id) {
		Role role = roleRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Role not found with ID: " + id));
		return new RoleResponse(role);
	}

	public RoleResponse addRole(PostRoleDAO postRole) {
		Role role = new Role();
		role.setRolename(postRole.getRolename());
		role.setDescription(postRole.getDescription());
		role.setStatus(postRole.getStatus());
		role.setCanView(postRole.getCanView());
		role.setCanAdd(postRole.getCanAdd());
		role.setCanEdit(postRole.getCanEdit());
		role.setCanDelete(postRole.getCanDelete());

		Role savedRole = roleRepo.save(role);
		return new RoleResponse(savedRole);
	}

	public RoleResponse updateRole(Integer id, PostRoleDAO postRole) {
		Role role = roleRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Role not found with ID: " + id));

		// Map fields from PostRoleDAO
		role.setRolename(postRole.getRolename());
		role.setDescription(postRole.getDescription());
		role.setStatus(postRole.getStatus());
		role.setCanView(postRole.getCanView());
		role.setCanAdd(postRole.getCanAdd());
		role.setCanEdit(postRole.getCanEdit());
		role.setCanDelete(postRole.getCanDelete());

		Role updatedRole = roleRepo.save(role);
		return new RoleResponse(updatedRole);
	}

	public void deleteRole(Integer id) {
		Role role = roleRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Role not found with ID: " + id));

		try {
			roleRepo.delete(role);
		} catch (Exception e) {
			throw new RuntimeException("Cannot delete role. It may be linked to users.");
		}
	}

}