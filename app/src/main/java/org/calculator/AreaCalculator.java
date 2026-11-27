package org.calculator;

import javax.swing.*;

public class AreaCalculator {
	JFrame frame = new JFrame("Shape Area Calculator");

	public static void main (String[] args) {
		System.out.println("Hello world");
	}
}

class Shape {
	String shapeName;

	Shape (String shape_name) {
		shapeName = shape_name;
	}

	public void setShapeName (String shape_name) {
		this.shapeName = shape_name;
	}
	public String getShapeName () {
		return this.shapeName;
	}
	public double computeArea (double area) {
		return (double)area;
	}
	public String displayArea () {
		return "";
	}
}

class Rectangle extends Shape {
	public Rectangle () {
		super("Rectangle");
	}
}

class Square extends Shape {
	public Square () {
		super("Square");
	}
}
class Triangle extends Shape {
	public Triangle () {
		super("Triangle");
	}
}
