package org.example;

import org.example.notification.NotificationService;
import org.example.notification.SmsService;

public class Main {
  public static void main() {
      NotificationService notification = new SmsService();
  //OrderService order = new OrderService(notification); // using constructor
      OrderService order = new OrderService();
      order.setNotification(notification);
      order.placeOrder();
    }
}

// A class should ask what it needs and do not build everything itself.
// That's why we use DI - Dependency Injection

// IOC - Inversion of control

// Java code - Objects
// Spring IOC container - Beans