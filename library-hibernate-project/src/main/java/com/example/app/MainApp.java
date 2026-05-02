package com.example.app;

import com.example.dao.LibraryDAO;
import com.example.entity.Library;

import java.util.Date;

public class MainApp {
    public static void main(String[] args) {

        LibraryDAO dao = new LibraryDAO();

        // Insert
        Library lib = new Library("Java Book", "Core Java", "Available", new Date());
        Library lib1 = new Library("Java Book", "Core Java", "Available", new Date());
        dao.insert(lib);
        System.out.println("Inserted!");

//        // Delete by ID (change ID accordingly)
//        dao.delete(1);
        System.out.println("Deleted!");
    }
}
