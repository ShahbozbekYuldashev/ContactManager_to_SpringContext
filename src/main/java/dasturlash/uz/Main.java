package dasturlash.uz;

import dasturlash.uz.config.Spring_Config;
import dasturlash.uz.controller.ContactController;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(Spring_Config.class);
        ContactController contactController = (ContactController) context.getBean("contactController");
        contactController.start();
    }
}