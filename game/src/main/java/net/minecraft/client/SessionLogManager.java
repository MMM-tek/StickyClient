package net.minecraft.client;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SessionLogManager {
   private static final SessionLogManager INSTANCE = new SessionLogManager();
   private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm:ss");
   private final List<String> entries = new ArrayList<>();
   private static final int MAX_ENTRIES = 200;

   public static SessionLogManager get() {
      return INSTANCE;
   }

   public void log(String message) {
      String line = "[" + LocalTime.now().format(TIME_FMT) + "] " + message;
      synchronized (entries) {
         entries.add(line);
         if (entries.size() > MAX_ENTRIES) {
            entries.remove(0);
         }
      }
   }

   public List<String> getEntries() {
      synchronized (entries) {
         return new ArrayList<>(entries);
      }
   }

   public void clear() {
      synchronized (entries) {
         entries.clear();
      }
   }
}
