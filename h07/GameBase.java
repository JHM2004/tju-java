package com.huawei.classroom.student.h07;

public class GameBase extends GameObject {
	
	private GameBase(int x, int y) {
		super(x, y);
		this.setHealth(500);
	}
	
	public static GameBase createGameBase(int x, int y) {
		GameBase gameBase = new GameBase(x, y);
		return gameBase;
	}

	public Building building(EnumObjectType type, int x, int y) {
		if (type == EnumObjectType.barrack) {
			Barrack barrack = new Barrack(x, y);
			barrack.setHealth(100);
			return barrack;
		}
		return null;
	}
}
