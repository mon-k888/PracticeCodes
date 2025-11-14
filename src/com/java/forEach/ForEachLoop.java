/**
 * 
 */
package com.java.forEach;

import java.util.Arrays;
import java.util.List;

/**
 * 
 */
public class ForEachLoop {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		withForEach();
		withOutForEach();

	}
    public static void withOutForEach() {
		
		
		System.out.println("without For Each");
	  
		
		List<Integer> inList=Arrays.asList(1,2,3,4,65,78,99,0,89);
		
		// older Impl 
		
		for(int i: inList) {
			
			System.out.println("Output of Collection-->" +i);
		}
		
		
	}
  public static void withForEach() {
	
	
	System.out.println("From withForEach");

	List<Integer> inList=Arrays.asList(1,2,3,4,65,78,99,0,89);
	
	inList.forEach(System.out::println);
	
	  
  }
}
