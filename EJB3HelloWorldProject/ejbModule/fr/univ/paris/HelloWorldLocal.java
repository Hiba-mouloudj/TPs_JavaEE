package fr.univ.paris;

import jakarta.ejb.Local;

@Local
public interface HelloWorldLocal {
	
	public String printHelloWorld();

}