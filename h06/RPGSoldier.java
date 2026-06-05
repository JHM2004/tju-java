package com.huawei.classroom.student.h06;

/**
 * 火箭兵
 */
public class RPGSoldier extends Soldier {
	
	public RPGSoldier(int x, int y) {
		super(50, 10, 10, x, y);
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
