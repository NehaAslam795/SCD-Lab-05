package com.hitms.lms;

import java.time.LocalDate;
import com.hitms.lms.util.LibraryUtils;
import com.hitms.lms.service.LibraryService;

public class Main {

    public static void main(String[] args) {

        // Testing LibraryUtils module
        System.out.println("===== LIBRARY UTILITIES =====");
        System.out.println(
            LibraryUtils.formatTitle(" the great gatsby ")
        );

        System.out.println(
            LibraryUtils.daysBetween(
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 1, 15)
            )
        );

        // Testing LibraryService module
        System.out.println("\n===== LIBRARY SERVICE =====");

        LibraryService library = new LibraryService();

        library.addBook("Java Programming");
        library.addBook("Software Engineering");

        library.displayAvailableBooks();

        library.issueBook("Java Programming");
        library.displayAvailableBooks();

        library.returnBook("Java Programming");
        library.displayAvailableBooks();
    }
}