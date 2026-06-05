package com.huawei.classroom.student.h17;

public abstract class GameObject {
	protected int x;
	protected int y;
	protected int health;
	protected int range;
	protected int strength;
	protected Player player;

	public GameObject(Player player, int x, int y) {
		this.player = player;
		this.x = x;
		this.y = y;
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public int getHealth() {
		if (isDestroyed()) {
			return 0;
		}
		return health;
	}

	public int getRange() {
		return range;
	}

	public int getStrength() {
		return strength;
	}

	public Player getPlayer() {
		return player;
	}

	public boolean isDestroyed() {
		return health <= 0;
	}

	public void move(int dx, int dy) {
		this.x += dx;
		this.y += dy;
	}

	public void setHealth(int health) {
		this.health = health;
	}

	public void setRange(int range) {
		this.range = range;
	}

	public void setStrength(int strength) {
		this.strength = strength;
	}

	public double distance(GameObject other) {
		int dx = this.x - other.x;
		int dy = this.y - other.y;
		return Math.sqrt(dx * dx + dy * dy);
	}

	public void attack(GameObject target) {
		if (isDestroyed()) {
			return;
		}
		if (distance(target) <= this.range) {
			target.health -= this.strength;
		}
	}

	public void attack() {
		if (isDestroyed()) {
			return;
		}
		GameObject target = BattleField.findNearestEnemy(this);
		if (target != null && distance(target) <= this.range) {
			target.health -= this.strength;
		}
	}

	@Override
	public String toString() {
		return this.getClass().getSimpleName() + "[player=" + player.getName() + ", x=" + x + ", y=" + y + ", health=" + health + "]";
	}
}
