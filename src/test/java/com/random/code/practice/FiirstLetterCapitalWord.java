package com.random.code.practice;

public class FiirstLetterCapitalWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String input ="my name is rakesh kumar";
String[] words =input.split(" ");
StringBuilder result= new StringBuilder();

for(String word:words) {
	
	//capitalize first letter and keep remaining  in lowercase
	if(!word.isEmpty()) {
		String capitalized =word.substring(0, 1).toUpperCase()+word.substring(1);
		result.append(capitalized).append(" ");
		
	}
}
System.out.println("output of capitalized :"+result.toString().trim());
	}

}
