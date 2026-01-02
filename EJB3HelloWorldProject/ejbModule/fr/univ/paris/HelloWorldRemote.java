package fr.univ.paris;

import jakarta.ejb.Remote;

@Remote
public interface HelloWorldRemote {
	
	public String printHelloWorld();

}
