package com.example.notification;
public class Main {
 public static void main(String[] args){
  NotificationManager m=NotificationManager.getInstance();
  m.notify("EMAIL","user@example.com","Your account was created.");
  m.notify("SMS","555-0100","Your verification code is 123456.");
  m.notify("PUSH","mobile-device-1","You have a new notification.");
 }
}