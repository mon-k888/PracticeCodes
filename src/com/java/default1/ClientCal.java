/**
 * 
 */
package com.java.default1;

/**
 * 
 */
public class ClientCal {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		CalculatorInterface chinese= new ChineseCalculator();
	    System.out.println(chinese.addition(6, 7));
	    System.out.println(chinese.divide(10, 5));
	    System.out.println(chinese.multiply(4, 5));
	    System.out.println(chinese.substract(9, 4));
	    System.out.println("-----------------");
	    
		CalculatorInterface indian= new IndianCalculator();
		  System.out.println(indian.addition(6, 7));
		  System.out.println(indian.divide(10, 5));
		  System.out.println(indian.multiply(4, 5));
		  System.out.println(indian.substract(9, 4));
		

	}

}
