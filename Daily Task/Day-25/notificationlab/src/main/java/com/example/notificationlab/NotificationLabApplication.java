package com.example.notificationlab;import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@SpringBootApplication
public class NotificationLabApplication {

	public static void main(String[] args) {

		ConfigurableApplicationContext context =
				SpringApplication.run(NotificationLabApplication.class, args);

		NotificationService service =
				context.getBean(NotificationService.class);

		service.notifyUser();

		Email e1 = context.getBean(Email.class);
		Email e2 = context.getBean(Email.class);

		System.out.println("Singleton: " +
				(e1 == e2));

		context.close();
	}
}