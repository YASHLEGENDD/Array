package task;

public class CountDigit {
	public static void main(String[] args) {
		String str = "Java123";
		int digit = 0;
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			if(ch >= '0' && ch <='9') {
				digit++;
			}
		}
		System.out.println("Digit Count :" + digit);
	}

}
