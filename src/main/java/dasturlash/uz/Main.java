package dasturlash.uz;

import dasturlash.uz.controller.ContactController;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring-config.xml");
        ContactController contactController = (ContactController) context.getBean("contactController");
        contactController.start();
    }
}