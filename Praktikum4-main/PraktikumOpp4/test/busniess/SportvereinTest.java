package busniess;


import static org.junit.jupiter.api.Assertions.*;

import java.util.function.BooleanSupplier;

import org.junit.jupiter.api.Test;

import business.Sportverein;

class SportvereinTest {

	

	@Test
	void test1() {
		
		Sportverein sportverein=new Sportverein("Turnverein 05", "Essen", 567, 399,new String [] {"Turnen,Gymnastik"});
		BooleanSupplier bs = () -> sportverein.getName().equals("Turnverein 05");
		assertTrue(bs);
		
		
	}
	
	@Test
	
	void Test2(){
		Throwable exc= assertThrows(IllegalArgumentException.class, () -> new Sportverein( "Turnverein 05" , "Essen", 567, 399,null));
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
