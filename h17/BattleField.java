package com.huawei.classroom.student.h17;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BattleField {
	private static List<Player> players = new ArrayList<Player>();
	private static List<GameObject> gameObjects = new ArrayList<GameObject>();
	private static Map<String, Map<String, Integer>> config = new HashMap<String, Map<String, Integer>>();

	public static void init(String fileName) throws Exception {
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
					String type = left.substring(0, dotIndex);
					String attr = left.substring(dotIndex + 1);
					if (!config.containsKey(type)) {
						config.put(type, new HashMap<String, Integer>());
					}
					config.get(type).put(attr, Integer.parseInt(right));
				}
			}
		}
		reader.close();
	}

	public static int getConfig(EnumObjectType type, String attr) {
		String typeName = type.name();
		if (config.containsKey(typeName) && config.get(typeName).containsKey(attr)) {
			return config.get(typeName).get(attr);
		}
		return 0;
	}

	public static void createPlayer(String name) {
		players.add(new Player(name));
	}

	public static List<Player> getAllPlayer() {
		return players;
	}

	public static GameBase createGameBase(Player player, int x, int y) {
		GameBase base = new GameBase(player, x, y);
		gameObjects.add(base);
		return base;
	}

	public static void addGameObject(GameObject obj) {
		gameObjects.add(obj);
	}

	public static List<GameObject> getAllGameObjects() {
		return gameObjects;
	}

	public static GameObject findNearestEnemy(GameObject attacker) {
		GameObject nearest = null;
		double minDistance = Double.MAX_VALUE;
		for (GameObject obj : gameObjects) {
			if (obj == attacker) {
				continue;
			}
			if (obj.isDestroyed()) {
				continue;
			}
			if (obj.getPlayer() == attacker.getPlayer()) {
				continue;
			}
			double dist = attacker.distance(obj);
			if (dist < minDistance) {
				minDistance = dist;
				nearest = obj;
			}
		}
		return nearest;
	}
}
