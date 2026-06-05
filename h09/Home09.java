package com.huawei.classroom.student.h09;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Home09 {
	public Home09() {
	}

	public int getDistinctCharCount(String s) {
		if (s == null) {
			return 0;
		}
		Set<Character> charSet = new HashSet<>();
		for (int i = 0; i < s.length(); i++) {
			charSet.add(s.charAt(i));
		}
		return charSet.size();
	}

	public char getFrequentChar(String s) {
		if (s == null || s.length() == 0) {
			return ' ';
		}
		Map<Character, Integer> charCount = new HashMap<>();
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			charCount.put(c, charCount.getOrDefault(c, 0) + 1);
		}
		char maxChar = ' ';
		int maxCount = 0;
		for (Map.Entry<Character, Integer> entry : charCount.entrySet()) {
			if (entry.getValue() > maxCount) {
				maxCount = entry.getValue();
				maxChar = entry.getKey();
			}
		}
		return maxChar;
	}

	public String getFrequentWord(String content) {
		if (content == null || content.length() < 2) {
			return null;
		}
		Map<String, Integer> wordCount = new HashMap<>();
		for (int i = 0; i < content.length() - 1; i++) {
			String word = content.substring(i, i + 2);
			wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
		}
		String maxWord = null;
		int maxCount = 0;
		for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
			if (entry.getValue() > maxCount) {
				maxCount = entry.getValue();
				maxWord = entry.getKey();
			}
		}
		return maxWord;
	}

	public void zipStringBufer(StringBuffer buf) {
		if (buf == null) {
			return;
		}
		int i = 0;
		while (i < buf.length()) {
			if (buf.charAt(i) == ' ') {
				buf.deleteCharAt(i);
			} else {
				i++;
			}
		}
	}
}
