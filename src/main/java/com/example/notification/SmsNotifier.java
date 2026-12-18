package com.example.notification;
public class SmsNotifier implements Notifier {
 public void send(String recipient,String message){System.out.println("SMS to "+recipient+": "+message);}
}