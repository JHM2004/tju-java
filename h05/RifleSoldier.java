package com.huawei.classroom.student.h05;

/**
 * 步枪兵
 */
public class RifleSoldier extends Soldier {
	
	public RifleSoldier() {
		super(50, 5);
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
