package com.huawei.classroom.student.h17;

public class RifleSoldier extends GameObject {

	public RifleSoldier(Player player, int x, int y) {
		super(player, x, y);
		this.health = BattleField.getConfig(EnumObjectType.rifleSoldier, "health");
		this.range = BattleField.getConfig(EnumObjectType.rifleSoldier, "range");
		this.strength = BattleField.getConfig(EnumObjectType.rifleSoldier, "strength");
	}
}
