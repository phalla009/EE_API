package com.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

import com.api.entities.Role;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoleResponse {
	private Integer id;
	private String rolename;
	private String description;
	private String status;
	private LocalDateTime createdAt;

	// Permissions
	private Boolean canView;
	private Boolean canAdd;
	private Boolean canEdit;
	private Boolean canDelete;

	public RoleResponse(Role role) {
		this.id = role.getId();
		this.rolename = role.getRolename();
		this.description = role.getDescription();
		this.status = role.getStatus() != null ? role.getStatus() : "Active";
		this.createdAt = role.getCreatedAt() != null ? role.getCreatedAt() : LocalDateTime.now();

		// Map permissions
		this.canView = role.getCanView() != null ? role.getCanView() : false;
		this.canAdd = role.getCanAdd() != null ? role.getCanAdd() : false;
		this.canEdit = role.getCanEdit() != null ? role.getCanEdit() : false;
		this.canDelete = role.getCanDelete() != null ? role.getCanDelete() : false;
	}
	

	// Getters & setters (optional if using Lombok)
	public Integer getId() {
		return id;
	}

	public String getRolename() {
		return rolename;
	}

	public String getDescription() {
		return description;
	}

	public String getStatus() {
		return status;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public Boolean getCanView() {
		return canView;
	}

	public Boolean getCanAdd() {
		return canAdd;
	}

	public Boolean getCanEdit() {
		return canEdit;
	}

	public Boolean getCanDelete() {
		return canDelete;
	}
}
