mport java.util.*;
import java.io.*;
import java.time.LocalDate;

// Book class
class Book implements Serializable {
    private static final long serialVersionUID = 1L;

    int id;
    String title;
    String author;
    boolean isIssued;
    String issuedTo;
    String issueDate;
    String returnDate;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
        this.issuedTo = "";
        this.issueDate = "";
        this.returnDate = "";
    }

    void displayBook() {
        System.out.println("\nBook ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Status: " + (isIssued ? "Issued" : "Available"));

        if (isIssued) {
            System.out.println("Issued To (Student ID): " + issuedTo);
            System.out.println("Issue Date: " + issueDate);
        }

        if (returnDate != null && !returnDate.isEmpty()) {
            System.out.println("Last Return Date: " + returnDate);
        }
        System.out.println("----------------------");
    }
}

// Student class
class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    int studentId;
    String name;
    String department;

    Student(int studentId, String name, String department) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
    }

    void displayStudent() {
        System.out.println("\nStudent ID: " + studentId);
        System.out.println("Student Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("----------------------");
    }
}

// Main Library Management System
public class LibraryManagementSystem {

    static ArrayList<Book> books = new ArrayList<>();
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Read an integer safely
    static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String value = sc.nextLine();

            try {
                return Integer.parseInt(value.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // ADMIN LOGIN
    static boolean adminLogin() {
        int attempts = 3;

        while (attempts > 0) {
            System.out.println("\n===== ADMIN LOGIN =====");
            System.out.print("Enter Username: ");
            String username = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            if (username.equals("vikas") && password.equals("vikas@26")) {
                System.out.println("\nLogin Successful!");
                return true;
            }

            attempts--;
            System.out.println("Invalid Username or Password!");
            System.out.println("Attempts remaining: " + attempts);
        }

        System.out.println("Access Denied!");
        return false;
    }

    // SAVE BOOKS
    static void saveBooks() {
        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream("books.dat"))) {
            out.writeObject(books);
        } catch (IOException e) {
            System.out.println("Error saving books: " + e.getMessage());
        }
    }

    // LOAD BOOKS
    @SuppressWarnings("unchecked")
    static void loadBooks() {
        File file = new File("books.dat");

        if (!file.exists()) {
            System.out.println("No previous book records.");
            return;
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            books = (ArrayList<Book>) in.readObject();
        } catch (Exception e) {
            System.out.println("Could not load old book records: " + e.getMessage());
            System.out.println("Rename or remove the old books.dat file to start with an empty book list.");
            books = new ArrayList<>();
        }
    }

    // SAVE STUDENTS
    static void saveStudents() {
        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream("students.dat"))) {
            out.writeObject(students);
        } catch (IOException e) {
            System.out.println("Error saving students: " + e.getMessage());
        }
    }

    // LOAD STUDENTS
    @SuppressWarnings("unchecked")
    static void loadStudents() {
        File file = new File("students.dat");

        if (!file.exists()) {
            System.out.println("No previous student records.");
            return;
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            students = (ArrayList<Student>) in.readObject();
        } catch (Exception e) {
            System.out.println("Could not load old student records: " + e.getMessage());
            System.out.println("Rename or remove the old students.dat file to start with an empty student list.");
            students = new ArrayList<>();
        }
    }

    // ADD BOOK
    static void addBook() {
        int id = readInt("Enter Book ID: ");

        for (Book b : books) {
            if (b.id == id) {
                System.out.println("Book ID already exists!");
                return;
            }
        }

        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        books.add(new Book(id, title, author));
        saveBooks();
        System.out.println("Book Added Successfully!");
    }

    // DISPLAY BOOKS
    static void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No Books Available!");
            return;
        }

        for (Book b : books) {
            b.displayBook();
        }
    }

    // SEARCH BOOK
    static void searchBook() {
        int id = readInt("Enter Book ID: ");

        for (Book b : books) {
            if (b.id == id) {
                b.displayBook();
                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // REGISTER STUDENT
    static void addStudent() {
        int id = readInt("Enter Student ID: ");

        for (Student s : students) {
            if (s.studentId == id) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        students.add(new Student(id, name, department));
        saveStudents();
        System.out.println("Student Registered Successfully!");
    }

    // DISPLAY STUDENTS
    static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No Students Registered!");
            return;
        }

        for (Student s : students) {
            s.displayStudent();
        }
    }

    // ADMIN DASHBOARD
    static void adminDashboard() {
        int totalBooks = books.size();
        int issuedBooks = 0;

        for (Book b : books) {
            if (b.isIssued) {
                issuedBooks++;
            }
        }

        int availableBooks = totalBooks - issuedBooks;

        System.out.println("\n===== ADMIN DASHBOARD =====");
        System.out.println("Total Books: " + totalBooks);
        System.out.println("Issued Books: " + issuedBooks);
        System.out.println("Available Books: " + availableBooks);
        System.out.println("Total Students: " + students.size());
        System.out.println("===========================");
    }

    // SEARCH STUDENT
    static void searchStudent() {
        int id = readInt("Enter Student ID: ");

        for (Student s : students) {
            if (s.studentId == id) {
                s.displayStudent();
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // ISSUE BOOK
    static void issueBook() {
        int studentId = readInt("Enter Student ID: ");
        Student foundStudent = null;

        for (Student s : students) {
            if (s.studentId == studentId) {
                foundStudent = s;
                break;
            }
        }

        if (foundStudent == null) {
            System.out.println("Student Not Registered!");
            return;
        }

        int id = readInt("Enter Book ID: ");

        for (Book b : books) {
            if (b.id == id) {
                if (!b.isIssued) {
                    b.isIssued = true;
                    b.issuedTo = String.valueOf(studentId);
                    b.issueDate = LocalDate.now().toString();
                    saveBooks();
                    System.out.println("Book Issued Successfully!");
                    System.out.println("Issue Date: " + b.issueDate);
                } else {
                    System.out.println("Book Already Issued!");
                }
                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // RETURN BOOK
    static void returnBook() {
        int id = readInt("Enter Book ID: ");

        for (Book b : books) {
            if (b.id == id) {
                if (b.isIssued) {
                    b.isIssued = false;
                    b.returnDate = LocalDate.now().toString();
                    b.issuedTo = "";
                    b.issueDate = "";
                    saveBooks();
                    System.out.println("Book Returned Successfully!");
                    System.out.println("Return Date: " + b.returnDate);
                } else {
                    System.out.println("Book Was Not Issued!");
                }
                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // MAIN METHOD: option 10 logs out; option 9 exits
    public static void main(String[] args) {
        loadBooks();
        loadStudents();

        boolean programRunning = true;

        while (programRunning) {
            if (!adminLogin()) {
                break;
            }

            boolean loggedIn = true;

            while (loggedIn && programRunning) {
                System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Book");
                System.out.println("2. Display Books");
                System.out.println("3. Search Book");
                System.out.println("4. Issue Book");
                System.out.println("5. Return Book");
                System.out.println("6. Register Student");
                System.out.println("7. Display Students");
                System.out.println("8. Search Student");
                System.out.println("9. Exit");
                System.out.println("10. Logout");
                System.out.println("11. Admin Dashboard");

                int choice = readInt("Enter Your Choice: ");

                switch (choice) {
                    case 1:
                        addBook();
                        break;
                    case 2:
                        displayBooks();
                        break;
                    case 3:
                        searchBook();
                        break;
                    case 4:
                        issueBook();
                        break;
                    case 5:
                        returnBook();
                        break;
                    case 6:
                        addStudent();
                        break;
                    case 7:
                        displayStudents();
                        break;
                    case 8:
                        searchStudent();
                        break;
                    case 9:
                        System.out.println("Thank You for Using Library Management System!");
                        programRunning = false;
                        loggedIn = false;
                        break;
                    case 10:
                        System.out.println("Admin Logged Out Successfully!");
                        loggedIn = false;
                        break;
                    case 11:
                        adminDashboard();
                        break;
                    default:
                        System.out.println("Invalid Choice!");
                }
            }
        }

        sc.close();
    }
}
