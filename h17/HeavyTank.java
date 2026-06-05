package com.huawei.classroom.student.h17;

public class HeavyTank extends GameObject {

	public HeavyTank(Player player, int x, int y) {
		super(player, x, y);
		this.health = BattleField.getConfig(EnumObjectType.heavyTank, "health");
		this.range = BattleField.getConfig(EnumObjectType.heavyTank, "range");
		this.strength = BattleField.getConfig(EnumObjectType.heavyTank, "strength");
	}
}
