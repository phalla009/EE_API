package com.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

import com.api.entities.User;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {
	private Integer id;
	private String username;
	private String email;
	private String phonenumber;
	private String role;
	private String status;
	private LocalDateTime createdAt;

	public UserResponse(User user) {
		this.id = user.getId();
		this.username = user.getUsername();
		this.email = user.getEmail();
		this.phonenumber = user.getPhonenumber();
		this.role = user.getRole() != null ? user.getRole().getRolename() : "USER";
		this.status = user.getStatus() != null ? user.getStatus() : "ACTIVE";
		this.createdAt = user.getCreatedAt() != null ? user.getCreatedAt() : LocalDateTime.now();
	}
}
