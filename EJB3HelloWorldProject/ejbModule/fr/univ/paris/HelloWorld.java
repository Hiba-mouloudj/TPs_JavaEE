package fr.univ.paris;

import jakarta.ejb.Stateless;
import jakarta.ejb.Local;
import jakarta.ejb.Remote;

@Stateless
@Remote(HelloWorldRemote.class)
@Local(HelloWorldLocal.class)
public class HelloWorld implements HelloWorldRemote, HelloWorldLocal {

    @Override
    public String printHelloWorld() {
        return "Hello World ";
    }
}

