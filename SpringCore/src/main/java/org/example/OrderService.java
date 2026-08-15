package org.example;

import org.example.payment.PaymentService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

//@Component
public class OrderService {

  //  @Autowired          Field injection
 private PaymentService paymentService;

 // Constructor injection

 //public OrderService(@Qualifier("cardPayment") PaymentService paymentService)
 public OrderService(PaymentService paymentService)
       {     this.paymentService = paymentService;  }
/* If you have only one constructor then you don't have to mention Autowired annotation for dependency
injection in modern spring */

//@Autowired    // Setter injection
//public void setPaymentService(PaymentService paymentService) {
//    this.paymentService = paymentService;
//
 public void placeOrder(){
     paymentService.pay();
     System.out.println("Order placed");
 }
}

/* In OrderService we are passing PaymentService as a dependency, however the problem is that
PaymentService is an interface and CardPayment or UpiPayment both implements it. So when we are
passing the object of PaymentService we have 2 options Card or Upi in that case Spring gets confused
so to solve this problem we have to use either @Primary or @Qualifier annotation. In Qualifier
annotation we have to pass the name of the bean inside through which we are injecting the dependency.
*/