package com.huawei.classroom.student.h07;

public class Barrack extends Building {

	public Barrack(int x, int y) {
		super(x, y);
	}

	public GameObject traing(EnumObjectType type) {
		GameObject gameObject = null;

		if (type == EnumObjectType.rifleSoldier) {
			gameObject = new RifleSoldier(this.getX(), this.getY());
		} else if (type == EnumObjectType.RPGSoldier) {
			gameObject = new RPGSoldier(this.getX(), this.getY());
		} else if (type == EnumObjectType.dog) {
			gameObject = new Dog(this.getX(), this.getY());
		}
		return gameObject;
	}

}
