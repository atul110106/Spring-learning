package org.example;

import org.example.OrderService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main{
    public static void main(String[] args){
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        OrderService order = context.getBean(OrderService.class);
        order.placeOrder();

//        PaymentService payment = context.getBean(PaymentService.class);
//        payment.pay();

        /* Cartservice we are using through dependency which we have imported through jar file.
        As we are using jar file therefore we cannot use @component to let spring manage this
        CartService file. We are using CartService as an external library, and it is
        present as .class file. And we can't edit .class file.
        */

//        CartService cs = new CartService();
//        cs.addToCart();

//        User user = context.getBean(User.class);
//        System.out.println(user.getName());

//        CartService cart = context.getBean(CartService.class);
//        cart.addToCart();
    }
}
