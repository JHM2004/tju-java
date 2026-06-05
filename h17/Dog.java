package com.huawei.classroom.student.h17;

public class Dog extends GameObject {

	public Dog(Player player, int x, int y) {
		super(player, x, y);
		this.health = BattleField.getConfig(EnumObjectType.dog, "health");
		this.range = BattleField.getConfig(EnumObjectType.dog, "range");
		this.strength = BattleField.getConfig(EnumObjectType.dog, "strength");
	}
}
