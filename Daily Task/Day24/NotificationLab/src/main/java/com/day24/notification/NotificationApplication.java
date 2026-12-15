package com.day24.notification;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class NotificationApplication {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("\n--- Notification Test ---");

        NotificationService service =
                context.getBean(NotificationService.class);

        service.notifyUser("Your application status has been updated.");

        System.out.println("\n--- @Primary Test ---");

        NotificationSender defaultSender =
                context.getBean(NotificationSender.class);

        defaultSender.sendNotification("This uses the primary sender.");

        System.out.println("\n--- Bean Scope Test ---");

        SingletonBean singleton1 = context.getBean(SingletonBean.class);
        SingletonBean singleton2 = context.getBean(SingletonBean.class);

        System.out.println("Singleton 1: " + System.identityHashCode(singleton1));
        System.out.println("Singleton 2: " + System.identityHashCode(singleton2));
        System.out.println("Same singleton: " + (singleton1 == singleton2));

        PrototypeBean prototype1 = context.getBean(PrototypeBean.class);
        PrototypeBean prototype2 = context.getBean(PrototypeBean.class);

        System.out.println("Prototype 1: " + System.identityHashCode(prototype1));
        System.out.println("Prototype 2: " + System.identityHashCode(prototype2));
        System.out.println("Same prototype: " + (prototype1 == prototype2));

        System.out.println("\n--- @Bean Test ---");

        MessageFormatter formatter = context.getBean(MessageFormatter.class);
        System.out.println(formatter.format("Application received."));

        System.out.println("\n--- @Repository Test ---");

        NotificationAuditRepository repository =
                context.getBean(NotificationAuditRepository.class);
        repository.saveLog("Notification sent successfully.");

        context.close();
    }
}
