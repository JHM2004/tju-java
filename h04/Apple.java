/**
 * 
 */
package com.huawei.classroom.student.h04;

/**
 * Apple类，表示苹果
 * @author Administrator
 *
 */
public class Apple {
	private String color;
	private int size;
	
	/**
	 * 默认构造函数，颜色默认为"red"
	 */
	public Apple() {
		this.color = "red";
	}
	
	/**
	 * 带参数的构造函数
	 * @param size 大小
	 * @param color 颜色
	 */
	public Apple(int size, String color) {
		this.size = size;
		this.color = color;
	}
	
	/**
	 * 获取颜色
	 * @return 颜色
	 */
	public String getColor() {
		return color;
	}
	
	/**
	 * 获取大小
	 * @return 大小
	 */
	public int getSize() {
		return size;
	}
}
