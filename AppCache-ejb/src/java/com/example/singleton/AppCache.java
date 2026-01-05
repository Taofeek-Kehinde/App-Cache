
package com.example.singleton;

import jakarta.ejb.Singleton;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import jakarta.ejb.Lock;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.LockType;
import java.util.HashMap;
import java.util.Map;
@Singleton
@Startup
public class AppCache {

    private Map<String, String> settings;
    private StringBuilder logs;
    
    
    @PostConstruct 
    private void init() {
        settings = new HashMap<>();
        logs = new StringBuilder();
        
        settings.put("appName", "MyApp");
        settings.put("version", "6.0");
        
        log("AppCache initialized at server startup");
    }
    
    @Lock(LockType.READ) 
    public String getSetting(String key) {
        return settings.get(key);
    }
    
    @Lock(LockType.WRITE) 
    
    public void updateSettings(String key, String value) {
        settings.put(key, value);
        log("Update settings: " + key + "=" + value);
    }
    
    @Lock(LockType.WRITE) 
    public void log (String message) {
        logs.append("[LOG] ")
               .append(message).append("| Time: ").append(System.currentTimeMillis()).append("\n");
    
}
    
    @Lock(LockType.READ)
    
        public String getLogs() {
            return logs.toString();
        }
    
}
