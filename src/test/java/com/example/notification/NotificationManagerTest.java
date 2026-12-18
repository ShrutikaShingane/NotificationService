package com.example.notification;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class NotificationManagerTest {
 @Test void sameInstanceReturned(){assertSame(NotificationManager.getInstance(),NotificationManager.getInstance());}
}