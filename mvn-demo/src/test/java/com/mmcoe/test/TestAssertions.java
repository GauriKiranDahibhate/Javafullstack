package com.mmcoe.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class TestAssertions {
	@Test
	public void TestAssert() {
		String s1="Hello";
		String s2="Hello";
		assertEquals(s1,s2);
	}
}
