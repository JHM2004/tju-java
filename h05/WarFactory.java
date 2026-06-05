package com.huawei.classroom.student.h05;

/**
 * 兵工厂类，可以建造坦克
 */
public class WarFactory extends GameObject {
	
	public WarFactory() {
		super(100);
	}
	
	/**
	 * 建造坦克
	 * @param type 类型
	 * @return 建造的坦克
	 */
	public Tank building(EnumObjectType type) {
		switch (type) {
			case mediumTank:
				return new MediumTank();
			case heavyTank:
				return new HeavyTank();
			default:
				return null;
		}
	}
}
