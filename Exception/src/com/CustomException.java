package com;


class InvalidPwd extends Exception{
	@Override
	public String getMessage() {
		return "Incorrect exception";
	}
	
}


public class CustomException{
	int pwd=345;
	String name="Preeti";
	
	public void getName(int pwd) {
		if(this.pwd==pwd) {
			System.out.println(name);
		}
		
		else {
		/*	System.out.println("Invalid  Password");
		}
				or
		*/
		
		try {
		throw new InvalidPwd();
		} catch(InvalidPwd i) {
			i.printStackTrace();
		} 
	    }
	}		
public static void main (String[] args) {
	CustomException ce = new CustomException();
	ce.getName(345);
	//System.out.println();
}
}
	

