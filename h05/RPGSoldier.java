package com.huawei.classroom.student.h05;

/**
 * 火箭兵
 */
public class RPGSoldier extends Soldier {
	
	public RPGSoldier() {
		super(50, 10);
	}
	
	@Override
	public void attack(GameObject target) {
		if (target instanceof Dog) {
			// 对战军犬可以一次击毙
			target.takeDamage(50);
		} else {
			target.takeDamage(attackPower);
		}
	}
}
