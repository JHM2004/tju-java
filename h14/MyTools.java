package com.huawei.classroom.student.h14;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MyTools {

	public MyTools() {
	}

	public Set<String> copyToTargetDirAndReturnNoExist(String studentListFile, String srcDir, String target) throws Exception {
		Set<String> noExistIds = new HashSet<>();
		Map<String, String[]> studentInfo = new HashMap<>();
		Map<String, Set<String>> classStudents = new HashMap<>();

		BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(studentListFile), "UTF-8"));
		String line;
		while ((line = reader.readLine()) != null) {
			String[] parts = line.split("\t");
			if (parts.length >= 3) {
				String id = parts[0];
				String name = parts[1];
				String className = parts[2];
				studentInfo.put(id, new String[] { name, className });
				if (!classStudents.containsKey(className)) {
					classStudents.put(className, new HashSet<>());
				}
				classStudents.get(className).add(id);
			}
		}
		reader.close();

		File srcDirFile = new File(srcDir);
		Set<String> existingIds = new HashSet<>();
		if (srcDirFile.exists() && srcDirFile.isDirectory()) {
			File[] files = srcDirFile.listFiles();
			if (files != null) {
				for (File file : files) {
					if (file.isFile() && file.getName().endsWith(".jpg")) {
						String fileName = file.getName();
						String id = fileName.replace(".jpg", "");
						existingIds.add(id);
					}
				}
			}
		}

		File targetDirFile = new File(target);
		if (!targetDirFile.exists()) {
			targetDirFile.mkdirs();
		}

		for (String className : classStudents.keySet()) {
			File classDir = new File(target, className);
			if (!classDir.exists()) {
				classDir.mkdirs();
			}
		}

		for (String id : studentInfo.keySet()) {
			if (!existingIds.contains(id)) {
				noExistIds.add(id);
			} else {
				String[] info = studentInfo.get(id);
				String name = info[0];
				String className = info[1];
				File srcFile = new File(srcDir, id + ".jpg");
				File targetFile = new File(new File(target, className), id + "_" + name + ".jpg");
				if (srcFile.exists()) {
					copyFile(srcFile, targetFile);
				}
			}
		}

		return noExistIds;
	}

	private void copyFile(File src, File dest) throws Exception {
		FileInputStream fis = new FileInputStream(src);
		FileOutputStream fos = new FileOutputStream(dest);
		byte[] buffer = new byte[1024];
		int len;
		while ((len = fis.read(buffer)) != -1) {
			fos.write(buffer, 0, len);
		}
		fos.close();
		fis.close();
	}
}
