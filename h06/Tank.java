package com.huawei.classroom.student.h06;

/**
 * 坦克基类
 */
public abstract class Tank extends GameObject {
	protected int attackPower;
	
	public Tank(int health, int attackPower, int attackRange, int x, int y) {
		super(health, x, y);
		this.attackPower = attackPower;
		this.attackRange = attackRange;
	}
	
	/**
	 * 攻击其他对象
	 * @param target 目标
	 */
	public void attack(GameObject target) {
		if (!isInRange(target)) {
			return; // 距离太远，攻击无效
		}
		target.takeDamage(attackPower);
	}
}
