package com.huawei.classroom.student.h19.q04;

public class StrUtil {
	public String removeDulpicatedChar(String str) {
		if (str == null || str.isEmpty()) {
			return str;
		}
		StringBuilder result = new StringBuilder();
		for (int i = 0; i < str.length(); i++) {
			char c = str.charAt(i);
			if (result.indexOf(String.valueOf(c)) == -1) {
				result.append(c);
			}
		}
		return result.toString();
	}
}
