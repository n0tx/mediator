package com.example.mediator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ExampleMediatorApplication {

	public static void main(String[] args) {
		// SpringApplication.run(ExampleMediatorApplication.class, args);

		ChatMediator mediator = new ChatMediatorImpl();

		User userRiki = new UserImpl(mediator, "Riki");
		User userBudi = new UserImpl(mediator, "Budi");
		User userAndi = new UserImpl(mediator, "Andi");

		mediator.addUser(userRiki);
		mediator.addUser(userBudi);
		mediator.addUser(userAndi);

		userRiki.send("Hello Guys!!");

	}

}
