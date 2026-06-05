package com.huawei.classroom.student.h18;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public class MyClassFactory {
	private Map<String, Map<String, Object>> config = new HashMap<String, Map<String, Object>>();

	public MyClassFactory(String fileName) throws Exception {
		BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(fileName), "UTF-8"));
		String line;
		while ((line = reader.readLine()) != null) {
			line = line.trim();
			if (line.isEmpty() || line.startsWith("#")) {
				continue;
			}
			String[] parts = line.split("=");
			if (parts.length == 2) {
				String left = parts[0].trim();
				String right = parts[1].trim();
				int dotIndex = left.lastIndexOf(".");
				if (dotIndex > 0) {
					String className = left.substring(0, dotIndex);
					String attr = left.substring(dotIndex + 1);
					if (!config.containsKey(className)) {
						config.put(className, new HashMap<String, Object>());
					}
					Object value;
					if (right.startsWith("\"") && right.endsWith("\"")) {
						value = right.substring(1, right.length() - 1);
					} else {
						value = Integer.parseInt(right);
					}
					config.get(className).put(attr, value);
				}
			}
		}
		reader.close();
	}

	@SuppressWarnings("unchecked")
	public <T> T createInstance(Class<T> clazz) throws Exception {
		String className = clazz.getName();
		T instance = clazz.getDeclaredConstructor().newInstance();
		if (config.containsKey(className)) {
			Map<String, Object> attrs = config.get(className);
			for (Map.Entry<String, Object> entry : attrs.entrySet()) {
				String attr = entry.getKey();
				Object value = entry.getValue();
				String setterName = "set" + attr.substring(0, 1).toUpperCase() + attr.substring(1);
				try {
					Method setter;
					if (value instanceof String) {
						setter = clazz.getMethod(setterName, String.class);
					} else {
						setter = clazz.getMethod(setterName, Integer.class);
						if (setter == null) {
							setter = clazz.getMethod(setterName, int.class);
						}
					}
					setter.invoke(instance, value);
				} catch (NoSuchMethodException e) {
					Method setter;
					if (value instanceof String) {
						setter = clazz.getMethod(setterName, String.class);
					} else {
						setter = clazz.getMethod(setterName, int.class);
					}
					setter.invoke(instance, value);
				}
			}
		}
		return instance;
	}
}
