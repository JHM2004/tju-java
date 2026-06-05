package com.huawei.classroom.student.h08;

public class LoginUtil {
	public LoginUtil() {
	}

	public void login(String username, String password) throws InvalidUserException {
		if (!"a".equals(username) || !"a".equals(password)) {
			throw new InvalidUserException("Invalid user");
		}
	}
}
