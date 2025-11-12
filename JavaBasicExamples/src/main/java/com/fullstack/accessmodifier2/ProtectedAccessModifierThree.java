package com.fullstack.accessmodifier2;

import com.fullstack.accessmodifiers.ProtectedAccessModifierTwo;

public class ProtectedAccessModifierThree extends ProtectedAccessModifierTwo {

	public static void main(String[] args) {

		ProtectedAccessModifierThree protectedAccssModThree = new ProtectedAccessModifierThree();

		System.out.println(protectedAccssModThree.companyName + "--- " + protectedAccssModThree.companyAddress);

		protectedAccssModThree.viewShow();
	}
}
