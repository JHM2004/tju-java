package com.huawei.classroom.student.h05;

/**
 * 游戏对象的基类
 */
public abstract class GameObject {
	protected int health;
	protected boolean destroyed;
	
	public GameObject(int health) {
		this.health = health;
		this.destroyed = false;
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
}
