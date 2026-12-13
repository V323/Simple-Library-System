import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class GUI extends JFrame {
    private ArrayList<LibraryItem> items;
    private DefaultListModel<LibraryItem> listModel;
    private JList<LibraryItem> itemList;

    private JButton addBookButton;
    private JButton borrowButton;
    private JButton returnButton;
    private JButton lateFeeButton;

    public GUI(ArrayList<LibraryItem> items) {
        this.items = items;

        setTitle("Library Management System");
        setSize(1000, 750);

        listModel = new DefaultListModel<>();
        for (int i = 0; i < items.size(); i++) {
            listModel.addElement(items.get(i));
        }

        itemList = new JList<>(listModel);
        add(new JScrollPane(itemList), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        addBookButton = new JButton("Add Book / Magazine");
        borrowButton = new JButton("Borrow Item");
        returnButton = new JButton("Return Item");
        lateFeeButton = new JButton("Calculate Late Fee");

        buttonPanel.add(addBookButton);
        buttonPanel.add(borrowButton);
        buttonPanel.add(returnButton);
        buttonPanel.add(lateFeeButton);

        add(buttonPanel, BorderLayout.SOUTH);

        addBookButton.addActionListener(new AddBookListener());
        borrowButton.addActionListener(new BorrowItemListener());
        returnButton.addActionListener(new ReturnItemListener());
        lateFeeButton.addActionListener(new CalculateLateFeeListener());

        setVisible(true);
    }

    private class AddBookListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String[] options = { "Book", "Magazine" };
            int choice = JOptionPane.showOptionDialog(
                    GUI.this,
                    "What type of item do you want to add?",
                    "Select Item Type",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]);

            if (choice == -1) {
                return;
            }

            String id = JOptionPane.showInputDialog(GUI.this, "Enter Item ID / ISBN:");
            if (id == null)
                return;
            id = id.trim();

            String title = JOptionPane.showInputDialog(GUI.this, "Enter Title:");
            if (title == null)
                return;
            title = title.trim();

            if (id.isEmpty() || title.isEmpty()) {
                JOptionPane.showMessageDialog(
                        GUI.this,
                        "ID and Title cannot be empty.",
                        "Missing Information",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            LibraryItem newItem;

            if (choice == 0) {
                String author = JOptionPane.showInputDialog(GUI.this, "Enter Author Name:");
                if (author == null)
                    return;
                author = author.trim();

                if (author.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            GUI.this,
                            "Author name cannot be empty.",
                            "Missing Information",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }
                newItem = new Book(id, author, title);

            } else {
                String issueInput = JOptionPane.showInputDialog(GUI.this, "Enter Issue Number:");
                if (issueInput == null)
                    return;

                int issueNumber;
                try {
                    issueNumber = Integer.parseInt(issueInput.trim());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                            GUI.this,
                            "Issue Number must be a valid integer.",
                            "Invalid Input",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                newItem = new Magazine(id, title, issueNumber);
            }

            items.add(newItem);
            listModel.addElement(newItem);

            JOptionPane.showMessageDialog(
                    GUI.this,
                    "Item added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private class BorrowItemListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int selectedIndex = itemList.getSelectedIndex();
            if (selectedIndex == -1) {
                JOptionPane.showMessageDialog(
                        GUI.this,
                        "Please select an item from the list first.",
                        "No Selection",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            LibraryItem selectedItem = listModel.getElementAt(selectedIndex);
            if (selectedItem.isBorrowed()) {
                JOptionPane.showMessageDialog(
                        GUI.this,
                        "This item is already borrowed by: " + selectedItem.getBorrowerName(),
                        "Already Borrowed",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            String borrowerName = JOptionPane.showInputDialog(GUI.this, "Enter Borrower Name:");
            if (borrowerName == null) {
                return;
            }
            borrowerName = borrowerName.trim();

            if (borrowerName.isEmpty()) {
                JOptionPane.showMessageDialog(
                        GUI.this,
                        "Borrower name cannot be empty.",
                        "Invalid Input",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            boolean borrowedSuccess = selectedItem.borrow(borrowerName);
            if (borrowedSuccess) {
                listModel.set(selectedIndex, selectedItem);
                JOptionPane.showMessageDialog(
                        GUI.this,
                        "Item borrowed successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    private class ReturnItemListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int selectedIndex = itemList.getSelectedIndex();
            if (selectedIndex == -1) {
                JOptionPane.showMessageDialog(
                        GUI.this,
                        "Please select an item from the list first.",
                        "No Selection",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            LibraryItem selectedItem = listModel.getElementAt(selectedIndex);
            if (!selectedItem.isBorrowed()) {
                JOptionPane.showMessageDialog(
                        GUI.this,
                        "This item is not currently borrowed.",
                        "Not Borrowed",
                        JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            String daysInput = JOptionPane.showInputDialog(GUI.this, "Enter days late (0 if on time):");
            if (daysInput == null) {
                return;
            }

            int daysLate;
            try {
                daysLate = Integer.parseInt(daysInput.trim());
                if (daysLate < 0) {
                    JOptionPane.showMessageDialog(
                            GUI.this,
                            "Days late cannot be negative.",
                            "Invalid Input",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        GUI.this,
                        "Please enter a valid integer number of days.",
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            double fee = selectedItem.giveBack(daysLate);
            listModel.set(selectedIndex, selectedItem);

            JOptionPane.showMessageDialog(
                    GUI.this,
                    "Item returned successfully.\nLate Fee: " + fee,
                    "Return Summary",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private class CalculateLateFeeListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int selectedIndex = itemList.getSelectedIndex();
            if (selectedIndex == -1) {
                JOptionPane.showMessageDialog(
                        GUI.this,
                        "Please select an item from the list first.",
                        "No Selection",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            LibraryItem selectedItem = listModel.getElementAt(selectedIndex);
            String daysInput = JOptionPane.showInputDialog(GUI.this, "Enter number of late days:");
            if (daysInput == null) {
                return;
            }

            int daysLate;
            try {
                daysLate = Integer.parseInt(daysInput.trim());
                if (daysLate < 0) {
                    JOptionPane.showMessageDialog(
                            GUI.this,
                            "Days late cannot be negative.",
                            "Invalid Input",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        GUI.this,
                        "Please enter a valid integer number of days.",
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            double fee = selectedItem.calculateLateFee(daysLate);
            JOptionPane.showMessageDialog(GUI.this, "Calculated Late Fee: " + fee, "Late Fee",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }
}