package com.example.notification;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class NotifierFactoryTest {
 @Test void emailCreated(){assertTrue(NotifierFactory.create("EMAIL") instanceof EmailNotifier);}
 @Test void smsCreated(){assertTrue(NotifierFactory.create("SMS") instanceof SmsNotifier);}
 @Test void pushCreated(){assertTrue(NotifierFactory.create("PUSH") instanceof PushNotifier);}
 @Test void unknownTypeRejected(){assertThrows(IllegalArgumentException.class,()->NotifierFactory.create("FAX"));}
}