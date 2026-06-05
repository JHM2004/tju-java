package com.huawei.classroom.student.h06;

/**
 * 军犬
 */
public class Dog extends GameObject {
	
	public Dog(int x, int y) {
		super(50, x, y);
		this.attackRange = 5;
	}
	
	/**
	 * 攻击其他对象
	 * @param target 目标
	 */
	public void attack(GameObject target) {
		if (!isInRange(target)) {
			return; // 距离太远，攻击无效
		}
		if (target instanceof Soldier) {
			// 对战人类时候一口毙命
			target.takeDamage(50);
		} else {
			target.takeDamage(5);
		}
	}
}
