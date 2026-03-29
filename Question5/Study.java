package Question5;

import java.util.Scanner;
import java.util.Stack;

class Book {
    protected String title;
    protected String author;
    protected int year;

    public Book(String title, String author, int year) {
        if (title.length() >= 255) {
            System.out.println("Invalid title!");
            this.title = "";
        } else {
            this.title = title;
        }

        if (author.length() >= 50) {
            System.out.println("Invalid author!");
            this.author = "";
        } else {
            this.author = author;
        }

        if (year <= 1800 || year >= 2026) {
            System.out.println("Invalid year!");
            this.year = 0;
        } else {
            this.year = year;
        }
    }

    public String getInfo() {
        return "Title: " + title + "\nAuthor: " + author + "\nYear of Publication: " + year;
    }
}

class GeneralBook extends Book {
    private String genre;

    public GeneralBook(String title, String author, int year, String genre) {
        super(title, author, year);

        if (genre.length() >= 30) {
            System.out.println("Invalid genre!");
            this.genre = "";
        } else {
            this.genre = genre;
        }
    }

    @Override
    public String getInfo() {
        return super.getInfo() + "\nGenre: " + genre;
    }
}

class ChildrenBook extends Book {
    private int minAge;
    private boolean hasVisualisation;

    public ChildrenBook(String title, String author, int year, int minAge, boolean hasVisualisation) {
        super(title, author, year);

        if (minAge < 3 || minAge > 12) {
            System.out.println("Invalid minAge!");
            this.minAge = 0;
        } else {
            this.minAge = minAge;
        }

        this.hasVisualisation = hasVisualisation;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + "\nMinimum Age: " + minAge + "\nHas Visualisation: " + hasVisualisation;
    }
}

class Library {
    private Stack<Book> books;
    private Scanner sc;

    public Library() {
        books = new Stack<>();
        sc = new Scanner(System.in);

        books.push(new Book("Why Black Moves First", "Wesley So", 2025));
        books.push(new GeneralBook("Inside Black Mesa", "Dr. Isaac Kleiner", 1997, "Documentary"));
        books.push(new ChildrenBook("Gut Science!", "Rachel Dawes", 2015, 5, true));
    }

    public void addBook() {
        System.out.println("\nBook Type:");
        System.out.println("1. Book");
        System.out.println("2. General Book");
        System.out.println("3. Children Book");
        System.out.print("Choice: ");
        int type = sc.nextInt();
        sc.nextLine();

        System.out.print("Title: ");
        String title = sc.nextLine();

        System.out.print("Author: ");
        String author = sc.nextLine();

        System.out.print("Year: ");
        int year = sc.nextInt();
        sc.nextLine();

        if (type == 1) {
            books.push(new Book(title, author, year));
        } else if (type == 2) {
            System.out.print("Genre: ");
            String genre = sc.nextLine();
            books.push(new GeneralBook(title, author, year, genre));
        } else if (type == 3) {
            System.out.print("Minimum Age: ");
            int minAge = sc.nextInt();
            sc.nextLine();
            System.out.print("Has Visualisation (true/false): ");
            boolean hasVis = sc.nextBoolean();
            sc.nextLine();
            books.push(new ChildrenBook(title, author, year, minAge, hasVis));
        } else {
            System.out.println("Invalid type!");
            return;
        }

        System.out.println("Book added!");
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }
        Stack<Book> temp = new Stack<>();
        while (!books.isEmpty()) {
            temp.push(books.pop());
        }
        System.out.println("\n=== BOOK LIST ===");
        while (!temp.isEmpty()) {
            Book b = temp.pop();
            books.push(b);
            System.out.println(b.getInfo());
            System.out.println();
        }
    }

    public void deleteBook() {
        if (books.isEmpty()) {
            System.out.println("No books to delete.");
            return;
        }
        System.out.print("Enter title to delete: ");
        String title = sc.nextLine();

        Stack<Book> temp = new Stack<>();
        boolean found = false;
        while (!books.isEmpty()) {
            Book b = books.pop();
            if (!found && b.title.equals(title)) {
                found = true;
                System.out.println("Deleted: " + b.title);
            } else {
                temp.push(b);
            }
        }
        while (!temp.isEmpty()) {
            books.push(temp.pop());
        }
        if (!found) {
            System.out.println("Book not found: " + title);
        }
    }
}

public class Study {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("\n=== LIBRARY OF ALEXANDRIA Restroration ===");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Delete Book");
            System.out.println("4. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                library.addBook();
            } else if (choice == 2) {
                library.viewBooks();
            } else if (choice == 3) {
                library.deleteBook();
            } else if (choice == 4) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid choice!");
            }
        } while (choice != 4);

        sc.close();
    }
}