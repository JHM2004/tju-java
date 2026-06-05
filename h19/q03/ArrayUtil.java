package com.huawei.classroom.student.h19.q03;

public class ArrayUtil {
	public int getMin(int[] arr) {
		if (arr == null || arr.length == 0) {
			throw new IllegalArgumentException("数组不能为空");
		}
		int min = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] < min) {
				min = arr[i];
			}
		}
		return min;
	}
}
