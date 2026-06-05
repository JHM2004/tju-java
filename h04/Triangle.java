/**
 * 
 */
package com.huawei.classroom.student.h04;

/**
 * Triangle类，表示三角形
 * @author Administrator
 *
 */
public class Triangle {
	private int a;
	private int b;
	private int c;
	
	/**
	 * 默认构造函数
	 */
	public Triangle() {
	}
	
	/**
	 * 设置边a
	 * @param a 边长
	 */
	public void setA(int a) {
		this.a = a;
	}
	
	/**
	 * 设置边b
	 * @param b 边长
	 */
	public void setB(int b) {
		this.b = b;
	}
	
	/**
	 * 设置边c
	 * @param c 边长
	 */
	public void setC(int c) {
		this.c = c;
	}
	
	/**
	 * 计算三角形面积（使用海伦公式）
	 * @return 面积
	 */
	public double getArea() {
		double s = (a + b + c) / 2.0;
		return Math.sqrt(s * (s - a) * (s - b) * (s - c));
	}
}
