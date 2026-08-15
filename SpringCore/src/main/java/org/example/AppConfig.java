package org.example;

import in.example.CartService;
import org.example.payment.CardPayment;
import org.example.payment.PaymentService;
import org.example.payment.UpiPayment;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import java.beans.BeanProperty;

@Configuration
@ComponentScan("org.example") /* Here we have to tell the name of the package where it has to scan to
find all the class with component annotation. If we don't  mention the package name it will still work because
 by default it will search in the same package where this AppConfig files are present. */

public class AppConfig {
    @Bean
    public User createUser() {
        return new User(28, "Aditya");
    }

    @Bean
    public CartService cartService() {
        return new CartService();
    }


    @Bean
//@Primary
    @Qualifier("cp")
    public PaymentService createCardPayment() {
        return new CardPayment();
    }

    @Bean
//@Primary
    @Qualifier("upi")
    public PaymentService createUpiPayment() {
        return new UpiPayment();
    }

/* In our case we have 2 classes implementing PaymentService interface. And, we have created the
    bean of both. However, we are passing PaymentService object as a dependency in OrderService.
    Spring will get confused which bean it has to pass. So, to get rid of this issue we can use
    either Primary or Qualifier annotation. If we are using primary we have to use annotation
    on of the beans. But in qualifier we have to use on both beans, and then we have to pass the
    name of the bean inside the Qualifier annotation in the other bean where we are passing
    as dependency. And the name of the bean is exactly the name of the method which is creating that
    bean. You can also create your own custom name for the bean which you can pass in the Qualifier
    annotation.
    */

    @Bean
 //   public OrderService createOrderService(PaymentService payment) {
        public OrderService createOrderService (@Qualifier("upi") PaymentService payment){
            return new OrderService(payment);
        }
    }


/* If we are using both @Bean and @Component annotation for the same class. It is still okay
as it will prioritise @Bean over @Component. Because in @Bean we are creating Bean manually then
passing it to spring IOC container to manage it but in @Component spring will create
and manage object.
*/