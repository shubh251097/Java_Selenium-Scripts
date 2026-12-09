package string_programs;

public class Count_Vowels_In_String {

	public static void main(String[] args) {

		String str = "Selenium Automation";

		int count = 0;

		for (int i = 0; i < str.length(); i++) {

			char ch = Character.toLowerCase(str.charAt(i));

			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {

				count++;
			}
		}

		System.out.println("Vowels count: " + count);
	}

}
