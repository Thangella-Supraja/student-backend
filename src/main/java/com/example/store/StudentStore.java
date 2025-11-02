package com.example.store;

import java.util.ArrayList;
import java.util.List;

public class StudentStore {
    private static StudentStore instance = new StudentStore();
    private List<String> students = new ArrayList<>();

    private StudentStore(){}

    public static StudentStore getInstance() { return instance; }

    public void add(String name, String id, String dept) {
        students.add(name + " | " + id + " | " + dept);
    }

    public List<String> getAll() { return students; }
}