package com.huawei.classroom.student.h17;

public class RPGSoldier extends GameObject {

	public RPGSoldier(Player player, int x, int y) {
		super(player, x, y);
		this.health = BattleField.getConfig(EnumObjectType.RPGSoldier, "health");
		this.range = BattleField.getConfig(EnumObjectType.RPGSoldier, "range");
		this.strength = BattleField.getConfig(EnumObjectType.RPGSoldier, "strength");
	}
}
