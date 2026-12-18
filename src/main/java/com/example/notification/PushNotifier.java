package com.example.notification;
public class PushNotifier implements Notifier {
 public void send(String recipient,String message){System.out.println("PUSH notification to "+recipient+": "+message);}
}