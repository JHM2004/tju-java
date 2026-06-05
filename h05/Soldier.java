package com.huawei.classroom.student.h05;

/**
 * 士兵基类
 */
public abstract class Soldier extends GameObject {
	protected int attackPower;
	protected static int livingSoldierCount = 0;
	protected static int deadedSoldierCount = 0;
	
	public Soldier(int health, int attackPower) {
		super(health);
		this.attackPower = attackPower;
		livingSoldierCount++;
	}
	
	@Override
	public void takeDamage(int damage) {
		this.health -= damage;
		if (this.health <= 0 && !this.destroyed) {
			this.destroyed = true;
			livingSoldierCount--;
			deadedSoldierCount++;
		}
	}
	
	public static int getLivingSoldierCount() {
		return livingSoldierCount;
	}
	
	public static int getDeadedSoldierCount() {
		return deadedSoldierCount;
	}
	
	/**
	 * 攻击其他对象
	 * @param target 目标
	 */
	public abstract void attack(GameObject target);
}
