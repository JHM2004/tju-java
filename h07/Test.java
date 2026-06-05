package com.huawei.classroom.student.h07;

public class Test {

	public Test() {
	}

	public static void main(String[] args) {
		GameBase gameBase = GameBase.createGameBase(10, 10);

		if (gameBase.getHealth() == 500) {
			System.out.println("ok1");
		}
		Barrack barrack = (Barrack) gameBase.building(EnumObjectType.barrack, 20, 20);
		if (barrack.getHealth() == 100) {
			System.out.println("ok2");
		}
		RifleSoldier rifleSoldier1 = (RifleSoldier) barrack.traing(EnumObjectType.rifleSoldier);
		if (rifleSoldier1.getHealth() == 50) {
			System.out.println("ok3");
		}
		RPGSoldier rPGSoldier1 = (RPGSoldier) barrack.traing(EnumObjectType.RPGSoldier);
		if (rPGSoldier1.getHealth() == 50) {
			System.out.println("ok4");
		}
		Dog dog1 = (Dog) barrack.traing(EnumObjectType.dog);
		if (dog1.getHealth() == 50) {
			System.out.println("ok5");
		}

		rPGSoldier1.move(10, 10);
		rifleSoldier1.attack(rPGSoldier1);
		if (rPGSoldier1.getHealth() == 50) {
			System.out.println("ok6");
		}

		rifleSoldier1.move(7, 6);
		rifleSoldier1.attack(rPGSoldier1);
		if (rPGSoldier1.getHealth() == 45) {
			System.out.println("ok7");
		}

		dog1.attack(rPGSoldier1);
		if (rPGSoldier1.getHealth() == 45) {
			System.out.println("ok8");
		}
		
		dog1.move(10, 10);
		rPGSoldier1.attack(dog1);
		if (dog1.getHealth() == 40) {
			System.out.println("ok9");
		}
		
		dog1.attack(rPGSoldier1);
		dog1.attack(rPGSoldier1);
		if (rPGSoldier1.isDestroyed() ) {
			System.out.println("ok10");
		}
		
		rifleSoldier1.attack(dog1);
		if (dog1.isDestroyed() ) {
			System.out.println("ok11");
		}
		if (Soldier.getDeadedSoldierCount() == 1) {
			System.out.println("ok12");
		}
		if (Soldier.getLivingSoldierCount() == 1) {
			System.out.println("ok13");
		}
		
		if (gameBase instanceof GameObject) {
			System.out.println("ok14");
		}

		if (rifleSoldier1 instanceof GameObject) {
			System.out.println("ok15");
		}
		if (barrack instanceof Building) {
			System.out.println("ok16");
		}

	}
}
