# Personal Library Manager 

**Author:** Rusell Ermina  
**Section:** G8

## Overview & Features

**Personal Library Manager** is a Java Swing desktop application for organizing a collection of books and borrowable library items. The project separates the data models, collection management service, and graphical user interface.

### Key Features
- **Add Books:** Enter a title, author, publication year, and genre to add a book with an auto-generated ID. Input validation enforces non-blank fields and a valid publication year.
- **Edit Selected Book:** Select a row in the table and click **Edit Selected** to update its title, year, author, and genre through interactive dialogs.
- **Delete Selected Item:** Select a row and click **Delete Selected** to remove the item from the library after a confirmation prompt.
- **Borrow & Return Tracking:** Click **Borrow / Return** on a selected borrowable item to check it out under a borrower's name or return it, automatically updating the **Status** column by available or borrowed by name.
- **Search & Clear:** Search items by title or author using the search bar, or click **Clear** to restore the full list.
- **Item Details Pop-up:** Double-click any row in the table to view the item's full formatted details.
- **Extensible Item Model:** Includes a Magazine model class (with issueNumber) alongside Book, both extending LibraryItem and implementing Borrowable.

---

## How to Run

### Option 1: Run in IntelliJ IDEA
1. Clone the repository:
   ```bash
   git clone https://github.com/rasle08/LibraryManager.git
   ```
2. Open the LibraryManager folder in **IntelliJ IDEA**.
3. Verify the Project SDK is set to **JDK 22** (under **File > Project Structure > Project**).
4. Open src/com/library/Main.java and click **Run** on Main.main().

### Option 2: Run from the Command Line
From the repository root directory:

```bash
javac -d out -sourcepath src src/com/library/Main.java
java -cp out com.library.Main
```

---

## Screenshot


![Personal Library Manager Screenshot](docs/screenshot.png)

---

## UML Class Diagram

![UML Class Diagram](docs/uml.png)

---

## Reflection

Building the Personal Library Manager taught me how to turn object-oriented concepts into a working Java Swing desktop application. The hardest part was making the mainFrame or the gui since i have no prior experience in making it, it literally took me so long to make it with so many trial and errors behind the scene. Designing the edit, search, and borrow/return workflows so the JTable always refreshed accurately after every action, including looking up items by ID via Library.getById() rather than relying on the current filtered table row index, also took careful debugging.

Through this project, I learned how separating data models (com.library.model), business logic (com.library.service), and presentation (com.library.ui) makes code much easier to maintain and extend. Working with Swing action listeners, mouse listeners, and modal dialogs also strengthened my understanding of event-driven programming and exception handling.

Each core OOP principle is applied directly in the codebase:

**Encapsulation:** Fields in LibraryItem (id, title, year), Book (author, genre, borrowed, borrowerName), Magazine (issueNumber), and Library (items, nextId) are private and accessed only through validated constructors, getters, setters, and state methods like borrow() and returnItem().

**Abstraction:** LibraryItem is an abstract class defining the shared structure and abstract getDetail() method, while the Borrowable interface defines the borrowing contract (borrow, returnItem, isBorrowed) without exposing internal state details.

**Inheritance:** Book and Magazine both extend LibraryItem to reuse common attributes and validation via super(...), and MainFrame extends JFrame to build the GUI window.

**Polymorphism:** Library manages an ArrayList<LibraryItem> holding any subclass, MainFrame calls item.getDetail() dynamically on a LibraryItem reference when double-clicking a row, and handleBorrowOrReturn() interacts with items through the Borrowable interface.


