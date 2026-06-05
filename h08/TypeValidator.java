package com.huawei.classroom.student.h08;

public class TypeValidator {
	public TypeValidator() {
	}

	public void validate(Object obj) {
		if (!(obj instanceof String)) {
			throw new IllegalArgumentException("Not a string type");
		}
	}
}
