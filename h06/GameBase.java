package com.huawei.classroom.student.h06;

/**
 * 玩家基地类
 */
public class GameBase extends GameObject {
	
	private GameBase(int x, int y) {
		super(500, x, y);
	}
	
	/**
	 * 创建玩家基地（单例模式）
	 * @param x x坐标
	 * @param y y坐标
	 * @return 玩家基地实例
	 */
	public static GameBase createGameBase(int x, int y) {
		return new GameBase(x, y);
	}
	
	/**
	 * 建造建筑物
	 * @param type 建筑类型
	 * @param x x坐标
	 * @param y y坐标
	 * @return 建造的建筑
	 */
	public GameObject building(EnumObjectType type, int x, int y) {
		switch (type) {
			case barrack:
				return new Barrack(x, y);
			case warFactory:
				return new WarFactory(x, y);
			default:
				return null;
		}
	}
}
