package com.huawei.classroom.student.h06;

/**
 * 兵工厂类，可以建造坦克
 */
public class WarFactory extends GameObject {
	
	public WarFactory(int x, int y) {
		super(100, x, y);
	}
	
	/**
	 * 建造坦克
	 * @param type 类型
	 * @return 建造的坦克
	 */
	public Tank building(EnumObjectType type) {
		switch (type) {
			case mediumTank:
				return new MediumTank(this.x, this.y);
			case heavyTank:
				return new HeavyTank(this.x, this.y);
			default:
				return null;
		}
	}
}
