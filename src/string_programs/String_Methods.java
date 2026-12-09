package string_programs;

public class String_Methods {

	public static void main(String[] args) {

		String name = "Shubham Sultane";

		System.out.println("Length: " + name.length());

		System.out.println("Uppercase: " + name.toUpperCase());

		System.out.println("Lowercase: " + name.toLowerCase());

		System.out.println("Character: " + name.charAt(0));

		System.out.println("Contains: " + name.contains("Sultane"));

		System.out.println("Starts With: " + name.startsWith("Shubham"));

		System.out.println("Substring: " + name.substring(0, 7));

		System.out.println("Replace: " + name.replace("Shubham", "Rahul"));

		System.out.println("Index: " + name.indexOf("Sultane"));

		System.out.println("Equals: " + name.equals("Shubham Sultane"));
	}

}
