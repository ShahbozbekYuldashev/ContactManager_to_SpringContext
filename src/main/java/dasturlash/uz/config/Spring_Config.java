package dasturlash.uz.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.util.Scanner;

@ComponentScan(basePackages = "dasturlash.uz")
@Configuration
public class Spring_Config {
    @Bean
    public Scanner strScanner() {
        return new Scanner(System.in);
    }
    @Bean
    public Scanner numScanner() {
        return new Scanner(System.in);
    }
}
