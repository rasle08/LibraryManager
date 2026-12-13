package com.library.ui;

import com.library.model.Book;
import com.library.model.Borrowable;
import com.library.model.LibraryItem;
import com.library.model.Magazine;
import com.library.service.Library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter; // Newly added (3rd commit for mainframe)
import java.awt.event.MouseEvent;   // Newly added (3rd commit for mainframe)
import java.util.List;

public class MainFrame extends JFrame {
    private static final String[] GENRES = {
            "Fiction", "Non-Fiction", "Science Fiction", "Fantasy", "History", "Biography", "Other"
    };

    private final Library library;
    private final DefaultTableModel tableModel;
    private final JTable table;

    private final JTextField titleInputBar;
    private final JTextField authorInputBar;
    private final JTextField yearInputBar;
    private final JComboBox<String> genreCombo;
    private final JTextField searchBar;

    public MainFrame() {
        this.library = new Library();

        setTitle("Personal Library Manager");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // North (Search Bar)
        JPanel northPanel = new JPanel();
        northPanel.setLayout(new BoxLayout(northPanel, BoxLayout.Y_AXIS));
        // Changed the format
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 8, 6));
        titleInputBar = new JTextField(24);
        yearInputBar = new JTextField(24);
        authorInputBar = new JTextField(24);
        genreCombo = new JComboBox<>(GENRES);

        formPanel.add(new JLabel("Title:"));
        formPanel.add(titleInputBar);
        formPanel.add(new JLabel("Author:"));
        formPanel.add(authorInputBar);
        formPanel.add(new JLabel("Year:"));
        formPanel.add(yearInputBar);
        formPanel.add(new JLabel("Genre:"));
        formPanel.add(genreCombo);

        JPanel formWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        formWrapper.add(formPanel);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        searchBar = new JTextField(20);
        JButton searchButton = new JButton("Search");
        JButton clearButton = new JButton("Clear");
        searchPanel.add(new JLabel("Search (Title/Author):"));
        searchPanel.add(searchBar);
        searchPanel.add(searchButton);
        searchPanel.add(clearButton);

        northPanel.add(formWrapper);
        northPanel.add(searchPanel);
        add(northPanel, BorderLayout.NORTH);

        // Center (Table)
        String[] columns = {"ID", "Title", "Author", "Year", "Genre", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // South (Action Buttons)
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        JButton addButton = new JButton("Add Book");
        JButton addMagazineButton = new JButton("Add Magazine");
        JButton editButton = new JButton("Edit Selected");
        JButton deleteButton = new JButton("Delete Selected");
        JButton borrowReturnButton = new JButton("Borrow / Return");

        buttonPanel.add(addButton);
        buttonPanel.add(addMagazineButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(borrowReturnButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // Event handlers (added during 2nd commit for mainframe)
        addButton.addActionListener(e -> handleAddBook());
        addMagazineButton.addActionListener(e -> handleAddMagazine());
        editButton.addActionListener(e -> handleEditBook());
        deleteButton.addActionListener(e -> handleDeleteBook());

        // Newly added during the 3rd commit (Search, clear, and borrow/return listeners)
        borrowReturnButton.addActionListener(e -> handleBorrowOrReturn());
        searchButton.addActionListener(e -> refreshTable(library.search(searchBar.getText())));
        clearButton.addActionListener(e -> {
            searchBar.setText("");
            refreshTable(library.getAll());
        });

        // Newly added during the 3rd commit for MainFrame (Polymorphism on double-click: call getDetail() via LibraryItem reference)
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    LibraryItem item = getSelectedItem();
                    if (item != null) {
                        JOptionPane.showMessageDialog(
                                MainFrame.this,
                                item.getDetail(),
                                "Item Details",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    }
                }
            }
        });

        refreshTable(library.getAll());
    }

    private void handleAddBook() {
        String title = titleInputBar.getText().trim();
        String author = authorInputBar.getText().trim();
        String yearText = yearInputBar.getText().trim();
        String genre = (String) genreCombo.getSelectedItem();

        if (title.isEmpty() || author.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Title and author cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int year;
        try {
            year = Integer.parseInt(yearText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Year must be a whole number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int id = library.generateId();
            Book book = new Book(id, title, year, author, genre);
            library.add(book);
            refreshTable(library.getAll());
            clearForm();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }
// Add magazine
    private void handleAddMagazine() {
        String title = titleInputBar.getText().trim();
        String yearText = yearInputBar.getText().trim();

        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Title cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int year;
        try {
            year = Integer.parseInt(yearText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Year must be a whole number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String issueText = JOptionPane.showInputDialog(this, "Enter issue number:");
        if (issueText == null) {
            return;
        }

        int issueNumber;
        try {
            issueNumber = Integer.parseInt(issueText.trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Issue number must be a whole number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int id = library.generateId();
            Magazine magazine = new Magazine(id, title, year, issueNumber);
            magazine.setIssueNumber(issueNumber);
            library.add(magazine);
            refreshTable(library.getAll());
            clearForm();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleEditBook() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            JOptionPane.showMessageDialog(this, "Please select a row first.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String newTitle = JOptionPane.showInputDialog(this, "New Title:", item.getTitle());
        if (newTitle == null) return;

        String newYearStr = JOptionPane.showInputDialog(this, "New Year:", item.getYear());
        if (newYearStr == null) return;

        try {
            int newYear = Integer.parseInt(newYearStr.trim());
            item.setTitle(newTitle);
            item.setYear(newYear);

            if (item instanceof Book) {
                Book book = (Book) item;
                String newAuthor = JOptionPane.showInputDialog(this, "New Author:", book.getAuthor());
                if (newAuthor == null) return;
                String newGenre = JOptionPane.showInputDialog(this, "New Genre:", book.getGenre());
                if (newGenre == null) return;
                book.setAuthor(newAuthor);
                book.setGenre(newGenre);
            }

            refreshTable(library.getAll());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Year must be a whole number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleDeleteBook() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            JOptionPane.showMessageDialog(this, "Please select a row to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Delete \"" + item.getTitle() + "\"?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            library.remove(item.getId());
            refreshTable(library.getAll());
        }
    }

    // Borrow and Return added during the 3rd commit
    private void handleBorrowOrReturn() {
        LibraryItem item = getSelectedItem();
        if (item == null) {
            JOptionPane.showMessageDialog(this, "Please select an item.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!(item instanceof Borrowable)) {
            JOptionPane.showMessageDialog(this, "This item cannot be borrowed.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        Borrowable borrowable = (Borrowable) item;
        try {
            if (borrowable.isBorrowed()) {
                borrowable.returnItem();
                JOptionPane.showMessageDialog(this, "Item returned.");
            } else {
                String borrower = JOptionPane.showInputDialog(this, "Enter borrower's name:");
                if (borrower == null) return;
                borrowable.borrow(borrower);
                JOptionPane.showMessageDialog(this, "Item borrowed.");
            }
            refreshTable(library.getAll());
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private LibraryItem getSelectedItem() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            return null;
        }
        int id = (int) tableModel.getValueAt(selectedRow, 0);
        return library.getById(id);
    }

    private void refreshTable(List<LibraryItem> itemsToShow) {
        tableModel.setRowCount(0);
        for (LibraryItem item : itemsToShow) {
            String author = "";
            String genre = "";
            if (item instanceof Book) {
                Book b = (Book) item;
                author = b.getAuthor();
                genre = b.getGenre();
            }

            String status = "N/A";
            if (item instanceof Borrowable) {
                Borrowable b = (Borrowable) item;
                if (b.isBorrowed()) {
                    if (item instanceof Book) {
                        status = "Borrowed by " + ((Book) item).getBorrowerName();
                    } else {
                        status = "Borrowed";
                    }
                } else {
                    status = "Available";
                }
            }

            tableModel.addRow(new Object[]{
                    item.getId(),
                    item.getTitle(),
                    author,
                    item.getYear(),
                    genre,
                    status
            });
        }
    }

    private void clearForm() {
        titleInputBar.setText("");
        authorInputBar.setText("");
        yearInputBar.setText("");
        genreCombo.setSelectedIndex(0);
    }
}