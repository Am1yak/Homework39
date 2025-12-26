package org.homework.homework39;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    public CommandLineRunner demo(CustomerDAO customerDAO) {
        return args -> {
            customerDAO.createTable();
            customerDAO.save(new Customer(0, "Oleg", "oleg@gmail.com", 543345));
            customerDAO.update(new Customer(1, "Oleg", "oleg1@gmail.com", 11111));
            customerDAO.delete(2);
            ArrayList<Customer> customers = (ArrayList<Customer>) customerDAO.findAll();
            for (Customer customer : customers) {
                System.out.println(customer);
            }
        };
    }

}
