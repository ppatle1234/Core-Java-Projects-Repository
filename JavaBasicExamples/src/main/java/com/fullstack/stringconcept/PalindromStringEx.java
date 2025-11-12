package com.fullstack.stringconcept;

public class PalindromStringEx {

	public static void main(String[] args) {
		String orgString = "naman";

		System.out.println(isPalindrom(orgString));

		/*
		 * String revString = ""; for (int i = orgString.length() - 1; i >= 0; i--) {
		 * 
		 * revString = revString + orgString.charAt(i); }
		 */

		/*
		 * if (orgString.equals(revString)) { System.out.println("Pal String"); } else {
		 * System.out.println("Not pal"); }
		 */

		// System.out.println(orgString.equals(revString) ? "Pal" : "Not Pal");
	}

	static boolean isPalindrom(String orgString) {
		String revString = "";
		for (int i = orgString.length() - 1; i >= 0; i--) {

			revString = revString + orgString.charAt(i);
		}

		return orgString.equals(revString) ? true : false;
	}

}
