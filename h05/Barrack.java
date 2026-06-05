package com.huawei.classroom.student.h05;

/**
 * 兵营类，可以训练士兵和军犬
 */
public class Barrack extends GameObject {
	
	public Barrack() {
		super(100);
	}
	
	/**
	 * 训练士兵或军犬
	 * @param type 类型
	 * @return 训练出的对象
	 */
	public GameObject traing(EnumObjectType type) {
		switch (type) {
			case rifleSoldier:
				return new RifleSoldier();
			case RPGSoldier:
				return new RPGSoldier();
			case dog:
				return new Dog();
			default:
				return null;
		}
	}
}
