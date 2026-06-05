package com.huawei.classroom.student.h05;

/**
 * 军犬
 */
public class Dog extends GameObject {
	
	public Dog() {
		super(50);
	}
	
	/**
	 * 攻击其他对象
	 * @param target 目标
	 */
	public void attack(GameObject target) {
		if (target instanceof Soldier) {
			// 对战人类时候一口毙命
			target.takeDamage(50);
		} else {
			target.takeDamage(5);
		}
	}
}
