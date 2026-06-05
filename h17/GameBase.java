package com.huawei.classroom.student.h17;

public class GameBase extends GameObject {

	public GameBase(Player player, int x, int y) {
		super(player, x, y);
		this.health = BattleField.getConfig(EnumObjectType.base, "health");
		this.range = BattleField.getConfig(EnumObjectType.base, "range");
		this.strength = BattleField.getConfig(EnumObjectType.base, "strength");
	}

	public GameObject building(EnumObjectType type, int x, int y) {
		if (type == EnumObjectType.barrack) {
			return new Barrack(this.player, x, y);
		} else if (type == EnumObjectType.warFactory) {
			return new WarFactory(this.player, x, y);
		}
		return null;
	}
}
