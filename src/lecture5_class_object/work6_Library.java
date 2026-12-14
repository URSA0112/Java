package lecture5_class_object;

import java.util.*;

class Book {
    String title;
    String genre;
    int quantity;

    Book(String title, int quantity, String genre) {
        this.title = title;
        this.quantity = quantity > 0 ? quantity : 1;
        this.genre = (genre != null && !genre.isBlank()) ? genre : "Unknown";
    }
}

class Library {
    private Book[] books;
    private int count;

    Library(int capacity) {
        this.books = new Book[capacity];
        this.count = 0;
    }

    Book[] getBooks() {
        return books;
    }

    int getCount() {
        return count;
    }

    // Check capacity before adding
    boolean addBook(String title, int quantity, String genre) {
        if (count >= books.length) {
            System.out.println("Library is full! Cannot add more categories.");
            return false;
        }
        books[count] = new Book(title, quantity, genre);
        count++;
        System.out.println(title + " " + quantity + " " + genre + " --> Successfully added ✅");
        return true;
    }

    // Search only up to 'count', return Book or null
    Book findByTitle(String title) {
        for (int i = 0; i < count; i++) {
            if (books[i] != null && books[i].title.equalsIgnoreCase(title)) {
                return books[i];
            }
        }
        return null;
    }

    // Borrow logic separated cleanly from search
    boolean borrow(String title) {
        Book found = findByTitle(title);
        if (found == null) {
            System.out.println("Book not found!");
            return false;
        }
        if (found.quantity < 1) {
            System.out.println("No copies left for: " + title);
            return false;
        }
        found.quantity--;
        System.out.println("Book found 📚 and successfully borrowed ✅: " + found.title);
        return true;
    }

    int countAvailable() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            if (books[i] != null && books[i].quantity > 0) {
                total += books[i].quantity;
            }
        }
        return total;
    }
}

public class work6_Library {
    public static void main(String[] args) {
        System.out.println("Library category amount: ");
        Scanner sc = new Scanner(System.in);
        int capacity = sc.nextInt();

        if (capacity >= 1) {
            Library library = new Library(capacity);
            boolean quit = false;

            while (!quit) {
                System.out.println("\n1-ADD, 2-SEE, 3-BORROW, 4-QUIT");
                int inputOption = sc.nextInt();
                sc.nextLine();

                switch (inputOption) {
                    case 4:
                        quit = true;
                        break;

                    case 1: {
                        System.out.println("Enter Book name:");
                        String title = sc.nextLine().trim();

                        if (!title.isBlank()) {
                            int quantity = 0;
                            boolean valid = false;

                            while (!valid) {
                                System.out.println("Quantity:");
                                quantity = sc.nextInt();
                                sc.nextLine();

                                if (quantity > 0) {
                                    valid = true;
                                } else {
                                    System.out.println("Quantity must be greater than 0");
                                }
                            }
                            System.out.println("Genre:");
                            String genre = sc.nextLine();

                            library.addBook(title, quantity, genre);
                        }
                        break;
                    }

                    case 2: {
                        Book[] books = library.getBooks();
                        if (library.getCount() == 0) {
                            System.out.println("Library is empty.");
                        } else {
                            for (int i = 0; i < library.getCount(); i++) {
                                System.out.printf("%d. %s : %d (%s)\n", i + 1, books[i].title, books[i].quantity, books[i].genre);
                            }
                            System.out.println("Total available copies: " + library.countAvailable());
                        }
                        break;
                    }

                    case 3: {
                        if (library.getCount() != 0) {
                            boolean validInput = false;
                            while (!validInput) {
                                System.out.println("Searching Book Name:");
                                String title = sc.nextLine().trim();
                                if (!title.isBlank()) {
                                    library.borrow(title);
                                    validInput = true;
                                } else {
                                    System.out.println("Invalid Book Name.");
                                }
                            }
                        } else {
                            System.out.println("Library is empty.");
                        }
                        break;
                    }

                    default:
                        System.out.println("Invalid Option");
                        break;
                }
            }
        } else {
            System.out.println("Library category can't be less than 1");
        }
        sc.close();
    }
}
