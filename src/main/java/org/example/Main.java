package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        // Tạo 3 đối tượng Book
        Book b1 = new Book("Java Programming", "Nguyen Van A", 120000);
        Book b2 = new Book("Data Structures", "Tran Thi B", 180000);
        Book b3 = new Book("Database Systems", "Le Van C", 150000);

        // Tạo mảng lưu các đối tượng Book
        Book[] books = {b1, b2, b3};

        // Duyệt mảng và in thông tin
        System.out.println("=== DANH SACH SACH ===");
        for (Book book : books) {
            book.printInfo();
        }
    }
}