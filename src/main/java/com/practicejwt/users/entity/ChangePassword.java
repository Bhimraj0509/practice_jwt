package com.practicejwt.users.entity;

import lombok.Data;

@Data
public class ChangePassword {
	private String email;
	private String newPassword;

}
