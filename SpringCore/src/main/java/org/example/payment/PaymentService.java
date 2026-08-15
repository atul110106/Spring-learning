package org.example.payment;
import org.springframework.stereotype.Component;


/* The @Component annotation in Spring Boot marks a java class as a Spring-managed bean,
 which instructs the inversion of control(IoC) container to automatically instantiate, configure, and manage its
  lifecycle. */
public interface PaymentService {
void pay();
}
