package com.library.ui;

import com.library.model.Book;
import com.library.model.Borrowable;
import com.library.model.LibraryItem;
import com.library.service.Library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {
    private static final String[] GENRES = {
            "Fiction", "Non-Fiction", "Science Fiction", "Fantasy", "History", "Biography", "Other"
    };

    private final Library library;
    private final DefaultTableModel tableModel;
    private final JTable table;

    private final JTextField titleField;
    private final JTextField authorField;
    private final JTextField yearField;
    private final JComboBox<String> genreCombo;
    private final JTextField searchField;

    public MainFrame() {
        this.library = new Library();

        setTitle("Personal Library Manager");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // North / ang search bar
        JPanel northPanel = new JPanel(new BorderLayout(5, 5));

        JPanel formPanel = new JPanel(new GridLayout(2, 4, 8, 8));
        titleField = new JTextField();
        authorField = new JTextField();
        yearField = new JTextField();
        genreCombo = new JComboBox<>(GENRES);

        formPanel.add(new JLabel("Title:"));
        formPanel.add(titleField);
        formPanel.add(new JLabel("Author:"));
        formPanel.add(authorField);
        formPanel.add(new JLabel("Year:"));
        formPanel.add(yearField);
        formPanel.add(new JLabel("Genre:"));
        formPanel.add(genreCombo);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");
        JButton clearButton = new JButton("Clear");
        searchPanel.add(new JLabel("Search (Title/Author):"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(clearButton);

        northPanel.add(formPanel, BorderLayout.CENTER);
        northPanel.add(searchPanel, BorderLayout.SOUTH);
        add(northPanel, BorderLayout.NORTH);

        // This is for da center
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

        // South for da action button
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        JButton addButton = newButton("Add Book");
        JButton editButton = new JButton("Edit Selected");
        JButton deleteButton = new JButton("Delete Selected");
        JButton borrowReturnButton = new JButton("Borrow / Return");

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(borrowReturnButton);
        add(buttonPanel, BorderLayout.SOUTH);

        refreshTable(library.getAll());
    }

    private JButton newButton(String text) {
        return new JButton(text);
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
        titleField.setText("");
        authorField.setText("");
        yearField.setText("");
        genreCombo.setSelectedIndex(0);
    }
}