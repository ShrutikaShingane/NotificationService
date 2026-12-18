package com.example.notification;
public final class NotificationManager {
 private static volatile NotificationManager instance;
 private NotificationManager(){}
 public static NotificationManager getInstance(){
  if(instance==null){synchronized(NotificationManager.class){if(instance==null)instance=new NotificationManager();}}
  return instance;
 }
 public void notify(String type,String recipient,String message){NotifierFactory.create(type).send(recipient,message);}
}