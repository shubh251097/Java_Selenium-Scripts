package string_programs;

public class Check_String_Is_Palindrome {

	public static void main(String[] args) {

		String str = "madam";

		String reverse = new StringBuilder(str).reverse().toString();

		if (str.equals(reverse)) {
			System.out.println("String is Palindrome");
		} else {
			System.out.println("String is Not Palindrome");
		}
	}

}
