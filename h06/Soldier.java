package com.huawei.classroom.student.h06;

/**
 * 士兵基类
 */
public abstract class Soldier extends GameObject {
	protected int attackPower;
	protected static int livingSoldierCount = 0;
	protected static int deadedSoldierCount = 0;
	
	public Soldier(int health, int attackPower, int attackRange, int x, int y) {
		super(health, x, y);
		this.attackPower = attackPower;
		this.attackRange = attackRange;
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
	public void attack(GameObject target) {
		if (!isInRange(target)) {
			return; // 距离太远，攻击无效
		}
		performAttack(target);
	}
	
	/**
	 * 执行实际攻击（子类实现特殊逻辑）
	 * @param target 目标
	 */
	protected abstract void performAttack(GameObject target);
}
