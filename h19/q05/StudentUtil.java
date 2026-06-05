package com.huawei.classroom.student.h19.q05;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentUtil {
	public List<String> sort(String fileName) {
		Map<String, Map<String, Integer>> studentScores = new HashMap<String, Map<String, Integer>>();
		try {
			BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(fileName), "UTF-8"));
			String line;
			while ((line = reader.readLine()) != null) {
				line = line.trim();
				if (line.isEmpty()) {
					continue;
				}
				String[] parts = line.split(",");
				if (parts.length >= 3) {
					String name = parts[0].trim();
					String subject = parts[1].trim();
					String scoreStr = parts[2].trim();
					if (scoreStr.endsWith(";")) {
						scoreStr = scoreStr.substring(0, scoreStr.length() - 1);
					}
					int score = Integer.parseInt(scoreStr);
					if (!studentScores.containsKey(name)) {
						studentScores.put(name, new HashMap<String, Integer>());
					}
					studentScores.get(name).put(subject, score);
				}
			}
			reader.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		List<String> names = new ArrayList<String>(studentScores.keySet());
		Collections.sort(names, new Comparator<String>() {
			@Override
			public int compare(String a, String b) {
				Map<String, Integer> scoresA = studentScores.get(a);
				Map<String, Integer> scoresB = studentScores.get(b);
				int totalA = 0;
				int totalB = 0;
				for (Integer score : scoresA.values()) {
					totalA += score;
				}
				for (Integer score : scoresB.values()) {
					totalB += score;
				}
				if (totalA != totalB) {
					return totalB - totalA;
				}
				int chineseA = scoresA.containsKey("语文") ? scoresA.get("语文") : 0;
				int chineseB = scoresB.containsKey("语文") ? scoresB.get("语文") : 0;
				if (chineseA != chineseB) {
					return chineseB - chineseA;
				}
				int mathA = scoresA.containsKey("数学") ? scoresA.get("数学") : 0;
				int mathB = scoresB.containsKey("数学") ? scoresB.get("数学") : 0;
				if (mathA != mathB) {
					return mathB - mathA;
				}
				int englishA = scoresA.containsKey("英语") ? scoresA.get("英语") : 0;
				int englishB = scoresB.containsKey("英语") ? scoresB.get("英语") : 0;
				return englishB - englishA;
			}
		});
		return names;
	}
}
