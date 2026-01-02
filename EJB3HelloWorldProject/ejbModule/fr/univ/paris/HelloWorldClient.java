package fr.univ.paris;

import javax.naming.Context;
import javax.naming.InitialContext;
import java.util.Properties;

public class HelloWorldClient {

    public static void main(String[] args) {
        try {
            Properties p = new Properties();
            p.put(Context.INITIAL_CONTEXT_FACTORY, "org.wildfly.naming.client.WildFlyInitialContextFactory");
            p.put(Context.PROVIDER_URL, "http-remoting://localhost:8080");

            Context ctx = new InitialContext(p);

            HelloWorldRemote helloWorldRemote = (HelloWorldRemote)
                ctx.lookup("ejb:/EJB3HelloWorldProject/HelloWorld!fr.univ.paris.HelloWorldRemote");

            System.out.println(helloWorldRemote.printHelloWorld());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
