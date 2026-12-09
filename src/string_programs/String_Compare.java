package string_programs;

public class String_Compare {

	public static void main(String[] args) {

		String str1 = "hello";
		String str2 = "hello";

		String str3 = new String("hello");
		String str4 = new String("hello");

		System.out.println(str1 == str2);
		System.out.println(str3.equals(str4));
		// System.out.println(c == d);

	}

}
