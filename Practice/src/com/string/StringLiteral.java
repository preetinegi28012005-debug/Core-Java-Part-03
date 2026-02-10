package com.string;

public class StringLiteral {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "Hello";
		String s1 = "Hello";
		String s2 = new String("Hi");
		String s3 = new String("Hi");
		
		System.out.println(s==s1);
		System.out.println(s2==s3);
		System.out.println(s.equals(s1));
		System.out.println(s2.equals(s3));

	}

}
