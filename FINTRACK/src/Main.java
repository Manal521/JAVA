
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Main {

    static final Color BACKGROUND = new Color(11, 17, 32);
    static final Color SIDEBAR = new Color(15, 24, 42);
    static final Color CARD = new Color(21, 31, 50);
    static final Color BLUE = new Color(86, 133, 255);
    static final Color WHITE = new Color(240, 244, 255);
    static final Color GREY = new Color(155, 166, 185);
    static final Color GREEN = new Color(46, 204, 113);
    static final Color RED = new Color(255, 99, 99);

    static BigDecimal totalIncome = BigDecimal.ZERO;
    static BigDecimal totalExpenses = BigDecimal.ZERO;

    static JLabel balanceValue;
    static JLabel incomeValue;
    static JLabel expenseValue;

    static DefaultTableModel tableModel;
    static JTable transactionTable;

    static final DecimalFormat MONEY = new DecimalFormat("#,##0.00");

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::createDashboard);
    }

    static void createDashboard() {

        JFrame frame = new JFrame("FINTRACK | Expense Management");
        frame.setSize(1200, 750);
        frame.setMinimumSize(new Dimension(850, 600));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(BACKGROUND);

        // SIDEBAR
        JPanel sidebar = new JPanel(new GridLayout(10, 1, 0, 8));
        sidebar.setBackground(SIDEBAR);
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(25, 15, 25, 15));

        JLabel logo = new JLabel("  FINTRACK");
        logo.setForeground(BLUE);
        logo.setFont(new Font("SansSerif", Font.BOLD, 24));

        sidebar.add(logo);
        sidebar.add(menuButton("Dashboard"));
        sidebar.add(menuButton("Transactions"));
        sidebar.add(menuButton("Income"));
        sidebar.add(menuButton("Expenses"));
        sidebar.add(menuButton("Budgets"));
        sidebar.add(menuButton("Reports"));
        sidebar.add(menuButton("Settings"));

        // MAIN CONTENT
        JPanel content = new JPanel(new BorderLayout(20, 25));
        content.setBackground(BACKGROUND);
        content.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // HEADER
        JLabel heading = new JLabel("Dashboard");
        heading.setForeground(WHITE);
        heading.setFont(new Font("SansSerif", Font.BOLD, 30));

        JLabel subtitle = new JLabel(
            "Welcome back! Here's your financial overview."
        );
        subtitle.setForeground(GREY);

        JPanel headingPanel = new JPanel(new GridLayout(2, 1, 0, 8));
        headingPanel.setBackground(BACKGROUND);
        headingPanel.add(heading);
        headingPanel.add(subtitle);

        JButton addButton = new JButton("+ Add Transaction");
        addButton.setBackground(BLUE);
        addButton.setForeground(WHITE);
        addButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        addButton.setFocusPainted(false);
        addButton.setBorderPainted(false);
        addButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addButton.setPreferredSize(new Dimension(175, 42));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BACKGROUND);
        header.add(headingPanel, BorderLayout.WEST);
        header.add(addButton, BorderLayout.EAST);

        // SUMMARY CARDS
        JPanel cards = new JPanel(new GridLayout(1, 3, 20, 0));
        cards.setBackground(BACKGROUND);

        JPanel balanceCard = createCard("Total Balance", BLUE);
        JPanel incomeCard = createCard("Total Income", GREEN);
        JPanel expenseCard = createCard("Total Expenses", RED);

        balanceValue = (JLabel) balanceCard.getComponent(1);
        incomeValue = (JLabel) incomeCard.getComponent(1);
        expenseValue = (JLabel) expenseCard.getComponent(1);

        cards.add(balanceCard);
        cards.add(incomeCard);
        cards.add(expenseCard);

        // TOP SECTION
        JPanel topSection = new JPanel(new BorderLayout(0, 25));
        topSection.setBackground(BACKGROUND);
        topSection.add(header, BorderLayout.NORTH);
        topSection.add(cards, BorderLayout.CENTER);

        // TRANSACTIONS TABLE
        JPanel recentPanel = new JPanel(new BorderLayout(0, 15));
        recentPanel.setBackground(BACKGROUND);
        recentPanel.setBorder(
            BorderFactory.createEmptyBorder(25, 0, 0, 0)
        );

        JLabel recentTitle = new JLabel("Recent Transactions");
        recentTitle.setForeground(WHITE);
        recentTitle.setFont(new Font("SansSerif", Font.BOLD, 21));

        String[] columns = {
            "Description", "Category", "Date", "Type", "Amount"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(tableModel);
        transactionTable = table;
        table.setBackground(CARD);
        table.setForeground(WHITE);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.setRowHeight(42);
        table.setGridColor(new Color(40, 52, 72));
        table.setSelectionBackground(BLUE);
        table.setSelectionForeground(WHITE);
        table.setFillsViewportHeight(true);

        table.getTableHeader().setBackground(SIDEBAR);
        table.getTableHeader().setForeground(WHITE);
        table.getTableHeader().setFont(
            new Font("SansSerif", Font.BOLD, 13)
        );
        table.getTableHeader().setPreferredSize(
            new Dimension(0, 40)
        );

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(
            new Color(40, 52, 72)
        ));
        scrollPane.getViewport().setBackground(CARD);

        JButton deleteButton = new JButton("Delete Selected");
        deleteButton.setBackground(RED);
        deleteButton.setForeground(WHITE);
        deleteButton.setFocusPainted(false);
        deleteButton.setBorderPainted(false);

        deleteButton.addActionListener(e -> deleteTransaction());

        JPanel tableHeader = new JPanel(new BorderLayout());
        tableHeader.setBackground(BACKGROUND);
        tableHeader.add(recentTitle, BorderLayout.WEST);
        tableHeader.add(deleteButton, BorderLayout.EAST);

        recentPanel.add(tableHeader, BorderLayout.NORTH);
        recentPanel.add(scrollPane, BorderLayout.CENTER);

        content.add(topSection, BorderLayout.NORTH);
        content.add(recentPanel, BorderLayout.CENTER);

        frame.add(sidebar, BorderLayout.WEST);
        frame.add(content, BorderLayout.CENTER);

        addButton.addActionListener(e -> showAddTransactionDialog(frame));

        frame.setVisible(true);
    }

    // SUMMARY CARD
    static JPanel createCard(String title, Color accent) {

        JPanel panel = new JPanel(new GridLayout(2, 1, 0, 15));
        panel.setBackground(CARD);
        panel.setBorder(BorderFactory.createEmptyBorder(
            20, 20, 20, 20
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(GREY);
        titleLabel.setFont(new Font("SansSerif", Font.PLAIN, 15));

        JLabel amountLabel = new JLabel("Rs. 0.00");
        amountLabel.setForeground(accent);
        amountLabel.setFont(new Font("SansSerif", Font.BOLD, 25));

        panel.add(titleLabel);
        panel.add(amountLabel);

        return panel;
    }

    // SIDEBAR BUTTON
    static JButton menuButton(String text) {

        JButton button = new JButton(text);
        button.setForeground(WHITE);
        button.setBackground(SIDEBAR);
        button.setFont(new Font("SansSerif", Font.PLAIN, 15));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // ADD TRANSACTION DIALOG
    static void showAddTransactionDialog(JFrame frame) {

        JTextField descriptionField = new JTextField();
        JTextField amountField = new JTextField();

        JTextField dateField = new JTextField(
            LocalDate.now().toString()
        );

        String[] categories = {
            "Food", "Shopping", "Bills", "Education",
            "Transport", "Entertainment", "Health", "Other"
        };

        JComboBox<String> categoryBox = new JComboBox<>(categories);

        String[] types = {"Income", "Expense"};
        JComboBox<String> typeBox = new JComboBox<>(types);

        JPanel panel = new JPanel(new GridLayout(5, 2, 12, 15));
        panel.setPreferredSize(new Dimension(380, 220));
        panel.setBackground(CARD);

        panel.add(dialogLabel("Description"));
        panel.add(descriptionField);

        panel.add(dialogLabel("Category"));
        panel.add(categoryBox);

        panel.add(dialogLabel("Type"));
        panel.add(typeBox);

        panel.add(dialogLabel("Amount (Rs.)"));
        panel.add(amountField);

        panel.add(dialogLabel("Date (YYYY-MM-DD)"));
        panel.add(dateField);

        int result = JOptionPane.showConfirmDialog(
            frame,
            panel,
            "Add New Transaction",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String description = descriptionField.getText().trim();
        String category = (String) categoryBox.getSelectedItem();
        String type = (String) typeBox.getSelectedItem();
        String date = dateField.getText().trim();

        try {

            BigDecimal amount = new BigDecimal(
                amountField.getText().trim()
            );

            LocalDate.parse(date);

            if (description.isEmpty()) {
                throw new IllegalArgumentException(
                    "Please enter a description."
                );
            }

            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException(
                    "Amount must be greater than zero."
                );
            }

            addTransaction(
                description, category, date, type, amount
            );

        } catch (NumberFormatException ex) {

            showError("Please enter a valid amount.");

        } catch (DateTimeParseException ex) {

            showError("Enter date in YYYY-MM-DD format.");

        } catch (IllegalArgumentException ex) {

            showError(ex.getMessage());
        }
    }

    static JLabel dialogLabel(String text) {

        JLabel label = new JLabel(text);
        label.setForeground(WHITE);
        label.setFont(new Font("SansSerif", Font.BOLD, 13));

        return label;
    }

    // ADD AND UPDATE TRANSACTION
    static void addTransaction(
        String description,
        String category,
        String date,
        String type,
        BigDecimal amount
    ) {

        tableModel.addRow(new Object[]{
            description,
            category,
            date,
            type,
            "Rs. " + MONEY.format(amount)
        });

        if (type.equals("Income")) {
            totalIncome = totalIncome.add(amount);
        } else {
            totalExpenses = totalExpenses.add(amount);
        }

        updateSummary();
    }

    // UPDATE DASHBOARD TOTALS
    static void updateSummary() {

        BigDecimal balance = totalIncome.subtract(totalExpenses);

        balanceValue.setText("Rs. " + MONEY.format(balance));
        incomeValue.setText("Rs. " + MONEY.format(totalIncome));
        expenseValue.setText("Rs. " + MONEY.format(totalExpenses));

        balanceValue.setForeground(
            balance.compareTo(BigDecimal.ZERO) < 0 ? RED : BLUE
        );
    }

    static void showError(String message) {

        JOptionPane.showMessageDialog(
            null,
            message,
            "Invalid Transaction",
            JOptionPane.ERROR_MESSAGE
        );
    }
    static void deleteTransaction() {

    int selectedRow = transactionTable.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(
            null, "Please select a transaction first."
        );
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(
        null,
        "Delete this transaction?",
        "Confirm Delete",
        JOptionPane.YES_NO_OPTION
    );

    if (confirm != JOptionPane.YES_OPTION) {
        return;
    }

    String type = tableModel.getValueAt(selectedRow, 3).toString();

    String amountText = tableModel.getValueAt(selectedRow, 4)
        .toString().replace("Rs. ", "").replace(",", "");

    BigDecimal amount = new BigDecimal(amountText);

    if (type.equals("Income")) {
        totalIncome = totalIncome.subtract(amount);
    } else {
        totalExpenses = totalExpenses.subtract(amount);
    }

    tableModel.removeRow(selectedRow);
    updateSummary();
}
}
