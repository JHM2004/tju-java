package com.huawei.classroom.student.h17;

public class WarFactory extends GameObject {

	public WarFactory(Player player, int x, int y) {
		super(player, x, y);
		this.health = BattleField.getConfig(EnumObjectType.warFactory, "health");
		this.range = BattleField.getConfig(EnumObjectType.warFactory, "range");
		this.strength = BattleField.getConfig(EnumObjectType.warFactory, "strength");
	}

	public GameObject building(EnumObjectType type) {
		if (type == EnumObjectType.heavyTank) {
			return new HeavyTank(this.player, this.x, this.y);
		} else if (type == EnumObjectType.mediumTank) {
			return new MediumTank(this.player, this.x, this.y);
		}
		return null;
	}
}
