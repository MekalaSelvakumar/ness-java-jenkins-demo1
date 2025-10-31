package com.learn.java_jenkins_demo1.util;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GreetingsTest {

	@BeforeEach
	void setUp() throws Exception {
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	 
	
	@Test
	void testSayHello() {
		Greetings greetings = new Greetings();
		String result = greetings.sayHello("JUnit");
		assertEquals("Hello, JUnit!", result);
	}

}
