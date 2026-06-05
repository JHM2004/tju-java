package com.huawei.classroom.student.h15;

public class ThreadUtil {
	private StringBuffer buffer;

	public ThreadUtil(StringBuffer buffer) {
		this.buffer = buffer;
	}

	public void start() {
		Thread thread = new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				buffer.append("ok");
			}
		});
		thread.start();
	}
}
