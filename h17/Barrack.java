package com.huawei.classroom.student.h17;

public class Barrack extends GameObject {

	public Barrack(Player player, int x, int y) {
		super(player, x, y);
		this.health = BattleField.getConfig(EnumObjectType.barrack, "health");
		this.range = BattleField.getConfig(EnumObjectType.barrack, "range");
		this.strength = BattleField.getConfig(EnumObjectType.barrack, "strength");
	}

	public GameObject traing(EnumObjectType type) {
		if (type == EnumObjectType.rifleSoldier) {
			return new RifleSoldier(this.player, this.x, this.y);
		} else if (type == EnumObjectType.RPGSoldier) {
			return new RPGSoldier(this.player, this.x, this.y);
		} else if (type == EnumObjectType.dog) {
			return new Dog(this.player, this.x, this.y);
		}
		return null;
	}
}
