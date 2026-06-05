package com.huawei.classroom.student.h06;

/**
 * 游戏对象的基类
 */
public abstract class GameObject {
	protected int health;
	protected boolean destroyed;
	protected int x;
	protected int y;
	protected int attackRange;
	
	public GameObject(int health, int x, int y) {
		this.health = health;
		this.destroyed = false;
		this.x = x;
		this.y = y;
		this.attackRange = 0;
	}
	
	public GameObject(int health) {
		this.health = health;
		this.destroyed = false;
		this.x = 0;
		this.y = 0;
		this.attackRange = 0;
	}
	
	public int getHealth() {
		return health;
	}
	
	public boolean isDestroyed() {
		return destroyed || health <= 0;
	}
	
	public void takeDamage(int damage) {
		this.health -= damage;
		if (this.health <= 0) {
			this.destroyed = true;
		}
	}
	
	public int getX() {
		return x;
	}
	
	public int getY() {
		return y;
	}
	
	/**
	 * 移动坐标
	 * @param dx x轴增量
	 * @param dy y轴增量
	 */
	public void move(int dx, int dy) {
		this.x += dx;
		this.y += dy;
	}
	
	/**
	 * 计算与另一个对象的距离
	 * @param target 目标对象
	 * @return 直线距离
	 */
	public double getDistance(GameObject target) {
		return Math.sqrt(Math.pow(this.x - target.x, 2) + Math.pow(this.y - target.y, 2));
	}
	
	/**
	 * 判断目标是否在攻击范围内
	 * @param target 目标
	 * @return true如果在范围内
	 */
	public boolean isInRange(GameObject target) {
		return getDistance(target) <= attackRange;
	}
}
