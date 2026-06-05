package com.huawei.classroom.student.h07;

public class Dog extends GameObject {

	public Dog(int x, int y) {
		super(x, y);
		this.setHealth(50);
		this.setStrength(5);
		this.setRange(5);
	}

	public void attack(GameObject soldier) {
		int dx = this.getX() - soldier.getX();
		int dy = this.getY() - soldier.getY();
		double dis = Math.pow(dx * dx + dy * dy, 0.5);
		if (this.getRange() < dis) {
			return;
		}
		if (soldier instanceof Soldier && !soldier.isDestroyed()) {
			soldier.setHealth(0);
			Soldier.livingSoldierCount--;
			Soldier.deadedSoldierCount++;
		} else if (!(soldier instanceof Soldier)) {
			soldier.setHealth(soldier.getHealth() - this.getStrength());
		}
	}

	public void attack(Soldier soldier) {
		int dx = this.getX() - soldier.getX();
		int dy = this.getY() - soldier.getY();
		double dis = Math.pow(dx * dx + dy * dy, 0.5);
		if (this.getRange() < dis) {
			return;
		}
		if (!soldier.isDestroyed()) {
			soldier.setHealth(0);
			Soldier.livingSoldierCount--;
			Soldier.deadedSoldierCount++;
		}
	}

}
