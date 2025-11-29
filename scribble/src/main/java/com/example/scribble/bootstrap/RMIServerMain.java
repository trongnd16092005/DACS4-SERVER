package com.example.scribble.bootstrap;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import com.example.scribble.service.BookServiceImpl;
import com.example.scribble.common.api.IBookService;


public class RMIServerMain {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.createRegistry(1099);
            IBookService bookService = new BookServiceImpl();
            registry.rebind("BookService", bookService);
            System.out.println("RMI Server started, BookService bound.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}