package com.huawei.classroom.student.h06;

/**
 * 步枪兵
 */
public class RifleSoldier extends Soldier {
	
	public RifleSoldier(int x, int y) {
		super(50, 5, 5, x, y);
	}
	
	@Override
	protected void performAttack(GameObject target) {
		if (target instanceof Dog) {
			// 对战军犬可以一次击毙
			target.takeDamage(50);
		} else {
			target.takeDamage(attackPower);
		}
	}
}
