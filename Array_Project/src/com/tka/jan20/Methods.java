package com.tka.jan20;

public class Methods {
//       Simple array method 
	    public static void main(String[] args) {

//	        int[] a = {10, 20, 30, 40};
//
//	        System.out.println(a[0]); 
//	        
//	       System.out.println(a[1]);
//	        System.out.println(a[2]); 
//	        System.out.println(a[3]); 
//	    }
	
//////	      Arrayloop Method
//	            int[] marks = {60, 70, 80, 90};
//
//	            for(int i = 0; i < marks.length; i++) {
//	                System.out.println(marks[i]);
//	            }
//	    
//	    	      Array Declaration & Allocation
//	    	        
////	    	       int[] arr = new int[3];
////
////	    	        arr[0] = 5;
////	    	        arr[1] = 15;
////	    	        arr[2] = 25;
////
////	    	        for(int i = 0; i < arr.length; i++) {
////	    	            System.out.println(arr[i]);
////	    	        }
//	    	        String[] names = {"Ram", "Shyam", "Amit"};
//
//	    	        for(String name : names) {
//	    	            System.out.println(name);
	    	   
	    int size =5;
	    int [] marks  = new int[size];
	    
	    marks [0]=78;
	    marks [1] = 85;
	    marks [2] =65;
	    marks [3] = 89;
	    marks [4] = 99;
	    
	    
	    System.out.println(marks);
	    
	    for (int i =0; i< marks.length;i++) {
	    	System.out.println(i+"---------->"+marks [i]);
	    }
	    	    
	    	for (int m:marks) {
	    		if (m>90) {
	    			System.out.println(m);
	    		}
	    	}	
	    
	    
	    
	    }
	    	
	    }
	    
	    
	    
	 
	    
	


