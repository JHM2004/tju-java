package com.huawei.classroom.student.h08;

public class Dog {
	private int feedCount = 0;

	public Dog() {
	}

	public void feed() throws Exception {
		feedCount++;
		if (feedCount > 3) {
			throw new Exception("I can not eat more!");
		}
	}
}
