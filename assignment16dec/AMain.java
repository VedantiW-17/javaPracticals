package assignment16dec;

import java.util.Scanner;

public class AMain {
public static void main(String[] args) {
	Scanner sc=new Scanner (System.in);
	String s ;
	A obj=new A();
	obj.stringPattern("ORANge is A Fruit or a cOlOr");
	obj.reverseEachWord("Java is easy");
	obj.reverseSentence("Java is easy");
	obj.removeSpace("Was it a car or a cat I saw ?");
	obj.removeSpecialSymbol("Was it a car or a cat I saw ?");
	
}
}
