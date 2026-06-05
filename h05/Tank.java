package com.huawei.classroom.student.h05;

/**
 * 坦克基类
 */
public abstract class Tank extends GameObject {
	protected int attackPower;
	
	public Tank(int health, int attackPower) {
		super(health);
		this.attackPower = attackPower;
	}
	
	/**
	 * 攻击其他对象
	 * @param target 目标
	 */
	public void attack(GameObject target) {
		if (target instanceof Dog) {
			target.takeDamage(attackPower);
		} else {
			target.takeDamage(attackPower);
		}
	}
}
