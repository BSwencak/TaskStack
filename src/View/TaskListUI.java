package View;

import Controller.TaskController;
import Model.Category;
import Controller.CategoryCntl;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class TaskListUI extends JFrame {
    private final TaskController taskController;
    private final CategoryCntl categoryCntl;
    public JButton newButton;
    public JButton exitButton;
    public JButton showDetailsButton;
    private JTable taskTable;
    private JPanel tablePanel;
    private JPanel buttonPanel;
    private JScrollPane tableScroller;
    public JButton deleteButton;
    public JButton showCompletedButton;
    public JComboBox categoryFilterBox;

    public TaskListUI(TaskController taskController) {
        this.taskController = taskController;
        this.categoryCntl = taskController.getCategoryCntl();
    }

    public void initComponents() {
        tablePanel = new JPanel();
        buttonPanel = new JPanel(new GridLayout(1, 4));

        taskTable = new JTable(taskController.getTaskTableModel());
        taskTable.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                           boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                Color color = CategoryRenderer.colorFor(categoryCntl, value);
                setBackground(isSelected ? color.darker() : color);
                setForeground(CategoryRenderer.textColorFor(color));
                return this;
            }
        });
        taskTable.getColumnModel().getColumn(0).setPreferredWidth(100);
        taskTable.getColumnModel().getColumn(1).setPreferredWidth(50);

        setupCategoryDropdown();
        setupPriorityDropdown();

        exitButton = new JButton("Exit");
        showDetailsButton = new JButton("Show Details");
        showDetailsButton.addActionListener(new DetailsButtonListener());

        newButton = new JButton("New");
        deleteButton = new JButton("Delete");
        showCompletedButton = new JButton("Hide Completed");
        buttonPanel.add(showCompletedButton);
        buttonPanel.add(newButton);
        buttonPanel.add(showDetailsButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(exitButton);

        tableScroller = new JScrollPane(taskTable);
        taskTable.setFillsViewportHeight(true);
        tableScroller.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        tableScroller.setPreferredSize(new Dimension(900, 350));
        tablePanel.add(tableScroller);

        this.setSize(1050, 400);
        this.setLocationRelativeTo(null);
        this.setContentPane(new JPanel(new BorderLayout()));
        this.getContentPane().add(buttonPanel, BorderLayout.SOUTH);
        this.getContentPane().add(tablePanel, BorderLayout.CENTER);
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filterPanel.add(new JLabel("Filter by Category:"));

        categoryFilterBox = new JComboBox<>();
        categoryFilterBox.setRenderer(new CategoryRenderer(categoryCntl));
        refreshCategoryFilter();
        filterPanel.add(categoryFilterBox);
        this.getContentPane().add(filterPanel, BorderLayout.NORTH);
        this.setTitle("Task Stack");
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent windowEvent) {
                taskController.saveData();

                dispose();
                System.exit(0);
            }
        });

    }

    public void refreshCategoryFilter() {
        Object currentSelecton = categoryFilterBox.getSelectedItem();

        ActionListener[] listeners = categoryFilterBox.getActionListeners();
        for (ActionListener listener : listeners) {
           categoryFilterBox.removeActionListener(listener);
        }

        categoryFilterBox.removeAllItems();
        categoryFilterBox.addItem("All");

        for (Category category : taskController.getCategoryCntl().getCategories()) {
            if (!category.getTitle().equals("")) {
                categoryFilterBox.addItem(category.getTitle());
            }
        }

        if (currentSelecton != null) {
            categoryFilterBox.setSelectedItem(currentSelecton);
        }else{
            categoryFilterBox.setSelectedItem("All");
        }

        for (ActionListener listener : listeners) {
            categoryFilterBox.addActionListener(listener);
        }
    }

    public void setupCategoryDropdown() {
        JComboBox<String> categoryDropdown = new JComboBox<>();

        java.util.List<Category> cats = new java.util.ArrayList<>(taskController.getCategoryCntl().getCategories());
        cats.sort(java.util.Comparator.comparing(Category::getTitle)); // blank first
        for (Category cat : cats) {
            categoryDropdown.addItem(cat.getTitle());
        }

        categoryDropdown.setRenderer(new CategoryRenderer(taskController.getCategoryCntl()));

        Runnable updateBox = () -> {
            Color c = CategoryRenderer.colorFor(taskController.getCategoryCntl(), categoryDropdown.getSelectedItem());
            categoryDropdown.setBackground(c);
            categoryDropdown.setForeground(CategoryRenderer.textColorFor(c));
        };
        categoryDropdown.addActionListener(e -> updateBox.run());
        updateBox.run();

        TableColumn categoryColumn = taskTable.getColumnModel().getColumn(4);
        categoryColumn.setCellEditor(new DefaultCellEditor(categoryDropdown));
    }

    public void setupPriorityDropdown() {
        String[] priorities = new String[]{"High", "Medium", "Low", ""};
        JComboBox<String> priorityDropdown = new JComboBox<>(priorities);

        TableColumn priorityColumn = taskTable.getColumnModel().getColumn(3);
        priorityColumn.setCellEditor(new DefaultCellEditor(priorityDropdown));
    }

    public void helpDelete() {
        if (taskTable.isEditing()) {
            taskTable.getCellEditor().cancelCellEditing();
        }
    }

    public int getSelectedRow() {

        int selectedTableRow = taskTable.getSelectedRow();

        if (selectedTableRow < 0) {
            return -1;
        }

        return taskTable.convertRowIndexToModel(selectedTableRow);
    }

    public class DetailsButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            int selectedTableRow = taskTable.getSelectedRow();
            int selectedModelRow = taskTable.convertRowIndexToModel(selectedTableRow);

            if (selectedModelRow < 0) {
                selectedModelRow = 0;
            }

            TaskListUI.this.taskController.getTaskDetailUI(selectedModelRow);
        }
    }


    {
// GUI initializer generated by IntelliJ IDEA GUI Designer
// >>> IMPORTANT!! <<<
// DO NOT EDIT OR ADD ANY CODE HERE!
        $$$setupUI$$$();
    }

    /**
     * Method generated by IntelliJ IDEA GUI Designer
     * >>> IMPORTANT!! <<<
     * DO NOT edit this method OR call it in your code!
     *
     * @noinspection ALL
     */
    private void $$$setupUI$$$() {
        final JPanel panel1 = new JPanel();
        panel1.setLayout(new com.intellij.uiDesigner.core.GridLayoutManager(2, 1, new Insets(0, 0, 0, 0), -1, -1));
        tablePanel = new JPanel();
        tablePanel.setLayout(new com.intellij.uiDesigner.core.GridLayoutManager(1, 6, new Insets(0, 0, 0, 0), -1, -1));
        panel1.add(tablePanel, new com.intellij.uiDesigner.core.GridConstraints(1, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_BOTH, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        newButton = new JButton();
        newButton.setText("New");
        tablePanel.add(newButton, new com.intellij.uiDesigner.core.GridConstraints(0, 2, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 1, false));
        exitButton = new JButton();
        exitButton.setText("Exit");
        tablePanel.add(exitButton, new com.intellij.uiDesigner.core.GridConstraints(0, 5, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        showDetailsButton = new JButton();
        showDetailsButton.setText("Show Details");
        tablePanel.add(showDetailsButton, new com.intellij.uiDesigner.core.GridConstraints(0, 3, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        deleteButton = new JButton();
        deleteButton.setText("Delete");
        tablePanel.add(deleteButton, new com.intellij.uiDesigner.core.GridConstraints(0, 4, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        showCompletedButton = new JButton();
        showCompletedButton.setText("Show Completed");
        tablePanel.add(showCompletedButton, new com.intellij.uiDesigner.core.GridConstraints(0, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        categoryFilterBox = new JComboBox();
        final DefaultComboBoxModel defaultComboBoxModel1 = new DefaultComboBoxModel();
        categoryFilterBox.setModel(defaultComboBoxModel1);
        tablePanel.add(categoryFilterBox, new com.intellij.uiDesigner.core.GridConstraints(0, 1, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new com.intellij.uiDesigner.core.GridLayoutManager(1, 1, new Insets(0, 0, 0, 0), -1, -1));
        panel1.add(buttonPanel, new com.intellij.uiDesigner.core.GridConstraints(0, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_BOTH, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        tableScroller = new JScrollPane();
        buttonPanel.add(tableScroller, new com.intellij.uiDesigner.core.GridConstraints(0, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_BOTH, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_WANT_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_WANT_GROW, null, null, null, 0, false));
        taskTable = new JTable();
        tableScroller.setViewportView(taskTable);
    }
}
