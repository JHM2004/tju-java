package com.huawei.classroom.student.h11;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Home11 {

	public Home11() {
	}

	public String getFrequentItem(String content) {
		if (content == null || content.length() == 0) {
			return "";
		}

		String[] transactions = content.split(";");
		Map<String, Integer> pairCount = new HashMap<>();

		for (String transaction : transactions) {
			String[] items = transaction.split(",");
			Arrays.sort(items);
			for (int i = 0; i < items.length; i++) {
				for (int j = i + 1; j < items.length; j++) {
					String pair = items[i] + "," + items[j];
					pairCount.put(pair, pairCount.getOrDefault(pair, 0) + 1);
				}
			}
		}

		String maxPair = "";
		int maxCount = 0;
		for (Map.Entry<String, Integer> entry : pairCount.entrySet()) {
			if (entry.getValue() > maxCount) {
				maxCount = entry.getValue();
				maxPair = entry.getKey();
			}
		}

		return maxPair;
	}
}
