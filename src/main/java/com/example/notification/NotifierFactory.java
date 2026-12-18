package com.example.notification;
import java.util.Locale;
public final class NotifierFactory {
 private NotifierFactory(){}
 public static Notifier create(String type){
  if(type==null) throw new IllegalArgumentException("Notifier type cannot be null");
  switch(type.trim().toUpperCase(Locale.ROOT)){
   case "EMAIL": return new EmailNotifier();
   case "SMS": return new SmsNotifier();
   case "PUSH": return new PushNotifier();
   default: throw new IllegalArgumentException("Unsupported notifier type: "+type);
  }
 }
}