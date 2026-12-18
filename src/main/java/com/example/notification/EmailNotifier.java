package com.example.notification;
public class EmailNotifier implements Notifier {
 public void send(String recipient,String message){System.out.println("EMAIL to "+recipient+": "+message);}
}