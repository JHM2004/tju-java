package com.huawei.classroom.student.h12;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Home12 {
	public Home12() {
	}

	public Set<String> getFrequentItem(String content, int n) {
		if (content == null || content.length() == 0 || n <= 0) {
			return null;
		}

		String[] transactions = content.split(";");
		List<List<String>> transactionList = new ArrayList<>();

		for (String transaction : transactions) {
			String[] items = transaction.split(",");
			List<String> itemList = new ArrayList<>();
			for (String item : items) {
				itemList.add(item);
			}
			Collections.sort(itemList);
			transactionList.add(itemList);
		}

		Map<Set<String>, Integer> combinationCount = new HashMap<>();

		for (List<String> items : transactionList) {
			if (items.size() < n) {
				continue;
			}
			generateCombinations(items, n, 0, new ArrayList<String>(), combinationCount);
		}

		Set<String> maxSet = null;
		int maxCount = 0;
		for (Map.Entry<Set<String>, Integer> entry : combinationCount.entrySet()) {
			if (entry.getValue() > maxCount) {
				maxCount = entry.getValue();
				maxSet = entry.getKey();
			}
		}

		return maxSet;
	}

	private void generateCombinations(List<String> items, int n, int start, List<String> current,
			Map<Set<String>, Integer> combinationCount) {
		if (current.size() == n) {
			Set<String> combination = new HashSet<>(current);
			combinationCount.put(combination, combinationCount.getOrDefault(combination, 0) + 1);
			return;
		}

		for (int i = start; i < items.size(); i++) {
			current.add(items.get(i));
			generateCombinations(items, n, i + 1, current, combinationCount);
			current.remove(current.size() - 1);
		}
	}
}
