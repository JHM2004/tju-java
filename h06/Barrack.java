package com.huawei.classroom.student.h06;

/**
 * 兵营类，可以训练士兵和军犬
 */
public class Barrack extends GameObject {
	
	public Barrack(int x, int y) {
		super(100, x, y);
	}
	
	/**
	 * 训练士兵或军犬
	 * @param type 类型
	 * @return 训练出的对象
	 */
	public GameObject traing(EnumObjectType type) {
		switch (type) {
			case rifleSoldier:
				return new RifleSoldier(this.x, this.y);
			case RPGSoldier:
				return new RPGSoldier(this.x, this.y);
			case dog:
				return new Dog(this.x, this.y);
			default:
				return null;
		}
	}
}
