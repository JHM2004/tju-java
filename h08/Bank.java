package com.huawei.classroom.student.h08;

public class Bank {
	private int balance = 0;

	public Bank() {
	}

	public void save(int amount) {
		balance += amount;
	}

	public void get(int amount) throws NoMoneyException {
		if (amount > balance) {
			throw new NoMoneyException("No enough money");
		}
		balance -= amount;
	}
}
