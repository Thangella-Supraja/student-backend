package com.example.store;
import java.util.HashMap;
import java.util.Map;

public class InMemoryUserStore {
    private static final Map<String, String> users = new HashMap<>();
    static {
        users.put("admin", "admin");
    }


    public static boolean validate(String username, String password) {
        return users.containsKey(username) && users.get(username).equals(password);
    }
}