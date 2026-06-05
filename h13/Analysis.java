
package com.huawei.classroom.student.h13;

import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Analysis {
	private String[] chapters = null;

	public Analysis(String filename) throws Exception {
		String content = readFromTxt(filename);
		chapters = splitContentToChapter(content);
	}

	private String readFromTxt(String filename) throws Exception {
		Reader reader = null;
		try {
			StringBuffer buf = new StringBuffer();
			char[] chars = new char[1024];
			reader = new InputStreamReader(new FileInputStream(filename), "UTF-8");
			int readed = reader.read(chars);
			while (readed != -1) {
				buf.append(chars, 0, readed);
				readed = reader.read(chars);
			}
			return buf.toString();
		} finally {
			close(reader);
		}
	}

	public List<String> getTopNWords(int n) {
		Map<String, Integer> wordCount = new HashMap<>();
		for (String chapter : chapters) {
			String cleanChapter = chapter.replaceAll("[\\s\\p{Punct}\\pP\\pS\\pC\\pM]", "");
			for (int i = 0; i < cleanChapter.length() - 1; i++) {
				String word = cleanChapter.substring(i, i + 2);
				wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
			}
		}
		List<Map.Entry<String, Integer>> list = new ArrayList<>(wordCount.entrySet());
		Collections.sort(list, new Comparator<Map.Entry<String, Integer>>() {
			@Override
			public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
				return o2.getValue() - o1.getValue();
			}
		});
		List<String> result = new ArrayList<>();
		for (int i = 0; i < n && i < list.size(); i++) {
			result.add(list.get(i).getKey());
		}
		return result;
	}

	private void close(Closeable inout) {
		if (inout != null) {
			try {
				inout.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

	private String[] splitContentToChapter(String content) {
		String[] contents = content.split("第[一二三四五六七八九十百零]+回");
		List<String> chapterList = new ArrayList<>();
		for (String chapter : contents) {
			if (chapter != null && chapter.trim().length() > 0) {
				chapterList.add(chapter);
			}
		}
		return chapterList.toArray(new String[0]);
	}

	public int[] getStringFrequent(String str) throws Exception {
		int[] counts = new int[120];
		for (int i = 0; i < chapters.length && i < 120; i++) {
			String chapter = chapters[i];
			int count = 0;
			int index = 0;
			while ((index = chapter.indexOf(str, index)) != -1) {
				count++;
				index += str.length();
			}
			counts[i] = count;
		}
		return counts;
	}
}
