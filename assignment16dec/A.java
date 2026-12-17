package assignment16dec;

public class A {
	public void stringPattern(String s) {
		String s1 = " ";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (i == 0 || s.charAt(i - 1) == ' ') {
				if (ch >= 'a' && ch <= 'z') {
					ch = (char) (ch - 32);
				}
			} else {
				if (ch >= 'A' && ch <= 'Z') {
					ch = (char) (ch + 32);
				}
			}
			s1 = s1 + ch;
		}
		System.out.println(s1);
	}

	public void reverseEachWord(String s) {
		String s1 = "";
		int start = 0;
		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) == ' ') {
				for (int j = i - 1; j >= start; j--) {
					s1 = s1 + s.charAt(j);
				}
				s1 = s1 + " ";
				start = i + 1;
			}
		}
		for (int j = s.length() - 1; j >= start; j--) {
			s1 = s1 + s.charAt(j);
		}
		System.out.println(s1);
	}

	public void reverseSentence(String s) {
		String s1 = " ";
		int end = s.length();
		for (int i = s.length() - 1; i >= 0; i--) {
			if (s.charAt(i) == ' ') {
				for (int j = i + 1; j < end; j++) {
					s1 = s1 + s.charAt(j);
				}
				s1 = s1 + " ";
				end = i;
			}
		}
		for (int i = 0; i < end; i++) {
			s1 = s1 + s.charAt(i);
		}
		System.out.println(s1);
	}

	public void removeSpace(String s) {
		String s1 = "";
		int start=0;
		for (int i = start; i < s.length(); i++) {
			if (s.charAt(i) == ' ') {
				for (int j = start; j < i; j++) {
					s1 = s1 + s.charAt(j);
					start=i+1;
				}
			}
		}
		for(int i=start;i<s.length();i++) {
			s1=s1+s.charAt(i);
		}
		System.out.println(s1);
	}
	
	public void removeSpecialSymbol(String s) {
		String s1=" ";
		for(int i=0;i<s.length();i++) {
			char ch= s.charAt(i);
			if((ch>='a' && ch<='z')||(ch>='A' && ch<='Z')|| (ch>=0 && ch<=9 )|| ch==' ') {
				s1=s1+s.charAt(i);
			}
		}
		System.out.println(s1);
	}
}
