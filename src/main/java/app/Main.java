package app;

import dao.BookDao;
import dao.LoanDao;
import dao.StudentDao;
import entity.Book;
import entity.Loan;
import entity.Student;
import util.HibernateUtil;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final BookDao bookDao = new BookDao();
    private static final StudentDao studentDao = new StudentDao();
    private static final LoanDao loanDao = new LoanDao();

    public static void main(String[] args) {
        // Veritabanı bağlantısını test etmek için başlangıç
        HibernateUtil.getSessionFactory();

        while (true) {
            System.out.println("\n--- SMART LIBRARY PLUS ---");
            System.out.println("1 - Kitap Ekle");
            System.out.println("2 - Kitapları Listele");
            System.out.println("3 - Öğrenci Ekle");
            System.out.println("4 - Öğrencileri Listele");
            System.out.println("5 - Kitap Ödünç Ver");
            System.out.println("6 - Ödünç Listesini Görüntüle");
            System.out.println("7 - Kitap Geri Teslim Al");
            System.out.println("0 - Çıkış");
            System.out.print("Seçiminiz: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Buffer temizle

            switch (choice) {
                case 1 -> addBook();
                case 2 -> listBooks();
                case 3 -> addStudent();
                case 4 -> listStudents();
                case 5 -> borrowBook();
                case 6 -> listLoans();
                case 7 -> returnBook();
                case 0 -> {
                    HibernateUtil.shutdown();
                    System.out.println("Çıkış yapılıyor...");
                    return;
                }
                default -> System.out.println("Geçersiz seçim!");
            }
        }
    }

    private static void addBook() {
        System.out.print("Kitap Adı: ");
        String title = scanner.nextLine();
        System.out.print("Yazar: ");
        String author = scanner.nextLine();
        System.out.print("Yıl: ");
        int year = scanner.nextInt();

        Book book = new Book(title, author, year);
        bookDao.save(book);
        System.out.println("Kitap başarıyla eklendi.");
    }

    private static void listBooks() {
        List<Book> books = bookDao.getAll();
        System.out.println("\n--- Kitap Listesi ---");
        for (Book b : books) {
            System.out.println(b);
        }
    }

    private static void addStudent() {
        System.out.print("Öğrenci Adı: ");
        String name = scanner.nextLine();
        System.out.print("Bölüm: ");
        String dept = scanner.nextLine();

        Student student = new Student(name, dept);
        studentDao.save(student);
        System.out.println("Öğrenci eklendi.");
    }

    private static void listStudents() {
        List<Student> students = studentDao.getAll();
        System.out.println("\n--- Öğrenci Listesi ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private static void borrowBook() {
        System.out.print("Öğrenci ID: ");
        Long studentId = scanner.nextLong();
        System.out.print("Kitap ID: ");
        Long bookId = scanner.nextLong();

        Student student = studentDao.getById(studentId);
        Book book = bookDao.getById(bookId);

        if (student == null || book == null) {
            System.out.println("Hata: Öğrenci veya Kitap bulunamadı.");
            return;
        }

        if ("BORROWED".equals(book.getStatus())) {
            System.out.println("Bu kitap şu an başkasında (BORROWED).");
            return;
        }

        // Kitap durumunu güncelle
        book.setStatus("BORROWED");
        bookDao.update(book);

        // Loan kaydı oluştur
        Loan loan = new Loan(student, book, LocalDate.now());
        loanDao.save(loan);

        System.out.println("Kitap ödünç verildi.");
    }

    private static void listLoans() {
        List<Loan> loans = loanDao.getAll();
        System.out.println("\n--- Ödünç Listesi ---");
        System.out.printf("%-20s %-20s %-15s %-15s%n", "Öğrenci", "Kitap", "Alış Tarihi", "İade Tarihi");
        for (Loan l : loans) {
            System.out.printf("%-20s %-20s %-15s %-15s%n",
                    l.getStudent().getName(),
                    l.getBook().getTitle(),
                    l.getBorrowDate(),
                    (l.getReturnDate() == null ? "Teslim Edilmedi" : l.getReturnDate())
            );
        }
    }

    private static void returnBook() {
        System.out.print("İade edilecek Kitap ID: ");
        Long bookId = scanner.nextLong();

        Loan activeLoan = loanDao.getActiveLoanByBookId(bookId);

        if (activeLoan == null) {
            System.out.println("Bu kitap için aktif bir ödünç kaydı bulunamadı.");
            return;
        }

        // İade işlemleri
        activeLoan.setReturnDate(LocalDate.now());
        loanDao.update(activeLoan);

        Book book = activeLoan.getBook();
        book.setStatus("AVAILABLE");
        bookDao.update(book);

        System.out.println("Kitap iade alındı.");
    }
}