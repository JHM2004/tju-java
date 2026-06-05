package com.huawei.classroom.student.h10;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Home10 {
	public Home10() {
	}

	public String orderChar(String content) {
		if (content == null || content.length() == 0) {
			return "";
		}

		Map<Character, Integer> charCount = new LinkedHashMap<>();
		Map<Character, Integer> firstAppear = new HashMap<>();

		for (int i = 0; i < content.length(); i++) {
			char c = content.charAt(i);
			charCount.put(c, charCount.getOrDefault(c, 0) + 1);
			if (!firstAppear.containsKey(c)) {
				firstAppear.put(c, i);
			}
		}

		List<Map.Entry<Character, Integer>> list = new ArrayList<>(charCount.entrySet());
		Collections.sort(list, new Comparator<Map.Entry<Character, Integer>>() {
			@Override
			public int compare(Map.Entry<Character, Integer> o1, Map.Entry<Character, Integer> o2) {
				if (o2.getValue().intValue() != o1.getValue().intValue()) {
					return o2.getValue() - o1.getValue();
				}
				return firstAppear.get(o1.getKey()) - firstAppear.get(o2.getKey());
			}
		});

		StringBuilder sb = new StringBuilder();
		for (Map.Entry<Character, Integer> entry : list) {
			sb.append(entry.getKey());
		}
		return sb.toString();
	}
}
