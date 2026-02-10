class Book {

    private String title;
    private boolean isIssued;

    // Constructor
    Book(String title) {
        this.title = title;
        this.isIssued = false; // initially not issued
    }

    // Issue book
    void issueBook() {
        if (isIssued) {
            System.out.println("Book already issued: " + title);
        } else {
            isIssued = true;
            System.out.println("Book issued successfully: " + title);
        }
    }

    // Return book
    void returnBook() {
        if (!isIssued) {
            System.out.println("Book was not issued: " + title);
        } else {
            isIssued = false;
            System.out.println("Book returned successfully: " + title);
        }
    }
}
