package com.huawei.classroom.student.h17;

public class MediumTank extends GameObject {

	public MediumTank(Player player, int x, int y) {
		super(player, x, y);
		this.health = BattleField.getConfig(EnumObjectType.mediumTank, "health");
		this.range = BattleField.getConfig(EnumObjectType.mediumTank, "range");
		this.strength = BattleField.getConfig(EnumObjectType.mediumTank, "strength");
	}
}
