package View;

import Controller.TaskController;
import Model.Category;
import Model.Task;
import Controller.CategoryCntl;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.*;
import javax.swing.*;
import javax.swing.plaf.FontUIResource;
import javax.swing.text.StyleContext;
import java.awt.*;
import java.util.List;


public class TaskUI extends JFrame {
    private final TaskController taskController;
    private final CategoryCntl categoryCntl;
    private final Map<String, Color> categoryColors = new HashMap<>();
    private int currentSelectedRow;
    private Task currentTask;
    private JPanel taskPanel;
    private JComboBox<String> taskCategory;
    private JTextField taskTitle;
    private JTextField taskSubtitle;
    private JComboBox<String> taskPriority;
    private JTextField taskDueDate;
    public JButton deleteButton;
    public JButton backButton;
    public JButton saveButton;
    private JCheckBox completeBox;
    private JLabel Completion;
    public JButton addCategoryButton;
    public JButton deleteCategoryButton;
    public JButton editCategoryButton;


    public TaskUI(TaskController newTaskController, int selectedRow) {

        taskController = newTaskController;
        categoryCntl = newTaskController.getCategoryCntl();
        currentSelectedRow = selectedRow;
        currentTask = taskController.getTask(selectedRow);

        setContentPane(taskPanel);
        setTitle("Task Stack");
        populateCategoryDropdown();
        populatePriorityDropdown();
        pack();
        setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e){
                backButton.doClick();
            }
        });

        parseTask();
    }

    public TaskUI(TaskController taskController) {

        this.taskController = taskController;
        this.categoryCntl = taskController.getCategoryCntl();

        currentTask = new Task();

        this.setContentPane(taskPanel);
        this.setTitle("Task Stack");
        populateCategoryDropdown();
        populatePriorityDropdown();
        this.setSize(600, 400);
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e){
                backButton.doClick();
            }
        });
        this.setLocationRelativeTo(null);

        parseTask();
    }

    private void populateCategoryDropdown() {
        taskCategory.removeAllItems();
        categoryColors.clear();
        List<Category> categories = new ArrayList<>(categoryCntl.getCategories());
        categories.sort(Comparator.comparing(Category::getTitle));
        for (Category category : categories) {
            taskCategory.addItem(category.getTitle());
            categoryColors.put(category.getTitle(), category.getColor());
        }
        setupCategoryRenderer();
    }

    private void setupCategoryRenderer() {
        taskCategory.setEditable(false);
        taskCategory.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                Color color = categoryColors.getOrDefault(value, Color.WHITE);
                setOpaque(true);
                setBackground(isSelected && index >= 0 ? color.darker() : color);
                setForeground(textColorFor(color));
                return this;
            }
            @Override
            public Dimension getPreferredSize() {
                Dimension dimension = super.getPreferredSize();
                dimension.height = Math.max(dimension.height, getFontMetrics(getFont()).getHeight()+2);
                return dimension;
            }
        });
        taskCategory.addActionListener(e -> updateCategoryBoxColor());
        updateCategoryBoxColor();
    }

    private Color textColorFor(Color color) {
        double lum = (0.299 * color.getRed() + 0.587 * color.getGreen() + 0.114 * color.getBlue()) / 255;
        return lum > 0.5 ? Color.BLACK : Color.WHITE;
    }

    private void updateCategoryBoxColor() {
        Color color = categoryColors.getOrDefault(getTaskCategory(), Color.WHITE);
        taskCategory.setBackground(color);
        taskCategory.setForeground(textColorFor(color));
    }

    public void changeCategoryDropdownColor(Color color) {
        taskCategory.setBackground(color);
    }

    public void removeCategoryFromDropdown(String title) {
        taskCategory.removeItem(title);
        categoryColors.remove(title);
        taskCategory.setSelectedItem("");
    }

    public void editCategoryFromDropdown(String oldTitle, String newTitle, Color newColor) {
        taskCategory.removeItem(oldTitle);
        categoryColors.remove(oldTitle);
        categoryColors.put(newTitle, newColor);
        taskCategory.addItem(newTitle);
        taskCategory.setSelectedItem(newTitle);
        taskCategory.repaint();
    }

    private void populatePriorityDropdown() {
        taskPriority.removeAllItems();
        taskPriority.addItem("");
        taskPriority.addItem("High");
        taskPriority.addItem("Medium");
        taskPriority.addItem("Low");
    }

    public void addAndSelectCategory(String title, Color color) {
        categoryColors.put(title, color);
        taskCategory.addItem(title);
        taskCategory.setSelectedItem(title);
    }

    public void helpDelete() {
        taskCategory.hidePopup();
        taskPriority.hidePopup();
    }

    public void parseTask() {
        taskTitle.setText(currentTask.getTitle());
        taskSubtitle.setText(currentTask.getSubtitle());
        taskDueDate.setText(currentTask.getDueDate());
        String priority = currentTask.getPriority();
        taskPriority.setSelectedItem(priority != null ? priority : "");
        taskCategory.setSelectedItem(currentTask.getCategory());
        completeBox.setSelected(currentTask.isCompleted());
    }

    public String getTaskTitle() {
        return taskTitle.getText();
    }

    public String getTaskSubtitle() {
        return taskSubtitle.getText();
    }

    public String getTaskDueDate() {
        return taskDueDate.getText();
    }

    public String getTaskPriority() {
        Object selected = taskPriority.getSelectedItem();
        return (selected != null) ? selected.toString() : "";
    }

    public String getTaskCategory() {
        Object selected = taskCategory.getSelectedItem();
        return (selected != null) ? selected.toString() : "";
    }

    public Color getTaskColor() {
        return categoryColors.getOrDefault(getTaskCategory(), Color.WHITE);
    }

    public int getCurrentSelectedRow() {
        return currentSelectedRow;
    }

    public boolean isCompleted() {
        return completeBox.isSelected();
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
        taskPanel = new JPanel();
        taskPanel.setLayout(new com.intellij.uiDesigner.core.GridLayoutManager(8, 6, new Insets(0, 0, 0, 0), -1, -1));
        final JLabel label1 = new JLabel();
        Font label1Font = this.$$$getFont$$$(null, -1, 28, label1.getFont());
        if (label1Font != null) label1.setFont(label1Font);
        label1.setHorizontalAlignment(0);
        label1.setHorizontalTextPosition(10);
        label1.setText("Task Details");
        taskPanel.add(label1, new com.intellij.uiDesigner.core.GridConstraints(0, 0, 1, 6, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label2 = new JLabel();
        label2.setText("Title:");
        taskPanel.add(label2, new com.intellij.uiDesigner.core.GridConstraints(1, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        taskTitle = new JTextField();
        taskPanel.add(taskTitle, new com.intellij.uiDesigner.core.GridConstraints(1, 1, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_WANT_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, new Dimension(150, -1), null, 0, false));
        final JLabel label3 = new JLabel();
        label3.setText("Subtitle:");
        taskPanel.add(label3, new com.intellij.uiDesigner.core.GridConstraints(2, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        taskSubtitle = new JTextField();
        taskPanel.add(taskSubtitle, new com.intellij.uiDesigner.core.GridConstraints(2, 1, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_WANT_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, new Dimension(150, -1), null, 0, false));
        final JLabel label4 = new JLabel();
        label4.setText("Due Date:");
        taskPanel.add(label4, new com.intellij.uiDesigner.core.GridConstraints(3, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        taskDueDate = new JTextField();
        taskPanel.add(taskDueDate, new com.intellij.uiDesigner.core.GridConstraints(3, 1, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_WANT_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, new Dimension(150, -1), null, 0, false));
        taskPriority = new JComboBox();
        taskPanel.add(taskPriority, new com.intellij.uiDesigner.core.GridConstraints(4, 1, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_WANT_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, new Dimension(150, -1), null, 0, false));
        final JLabel label5 = new JLabel();
        label5.setText("Category:");
        taskPanel.add(label5, new com.intellij.uiDesigner.core.GridConstraints(5, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        taskCategory = new JComboBox();
        taskCategory.setBackground(new Color(-14276565));
        taskCategory.setEditable(true);
        taskCategory.setForeground(new Color(-3025959));
        taskPanel.add(taskCategory, new com.intellij.uiDesigner.core.GridConstraints(5, 1, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_WANT_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, new Dimension(150, -1), null, 0, false));
        backButton = new JButton();
        backButton.setText("Back");
        taskPanel.add(backButton, new com.intellij.uiDesigner.core.GridConstraints(7, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        saveButton = new JButton();
        saveButton.setText("Save");
        taskPanel.add(saveButton, new com.intellij.uiDesigner.core.GridConstraints(7, 1, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        deleteButton = new JButton();
        deleteButton.setText("Delete");
        taskPanel.add(deleteButton, new com.intellij.uiDesigner.core.GridConstraints(7, 2, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label6 = new JLabel();
        label6.setText("Priority:");
        taskPanel.add(label6, new com.intellij.uiDesigner.core.GridConstraints(4, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        completeBox = new JCheckBox();
        completeBox.setText("");
        taskPanel.add(completeBox, new com.intellij.uiDesigner.core.GridConstraints(6, 1, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        Completion = new JLabel();
        Completion.setText("Completion:");
        taskPanel.add(Completion, new com.intellij.uiDesigner.core.GridConstraints(6, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        addCategoryButton = new JButton();
        addCategoryButton.setText("+");
        taskPanel.add(addCategoryButton, new com.intellij.uiDesigner.core.GridConstraints(5, 2, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        deleteCategoryButton = new JButton();
        deleteCategoryButton.setText("Delete");
        taskPanel.add(deleteCategoryButton, new com.intellij.uiDesigner.core.GridConstraints(5, 3, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        editCategoryButton = new JButton();
        editCategoryButton.setText("Edit");
        taskPanel.add(editCategoryButton, new com.intellij.uiDesigner.core.GridConstraints(5, 4, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
    }

    /**
     * @noinspection ALL
     */
    private Font $$$getFont$$$(String fontName, int style, int size, Font currentFont) {
        if (currentFont == null) return null;
        String resultName;
        if (fontName == null) {
            resultName = currentFont.getName();
        } else {
            Font testFont = new Font(fontName, Font.PLAIN, 10);
            if (testFont.canDisplay('a') && testFont.canDisplay('1')) {
                resultName = fontName;
            } else {
                resultName = currentFont.getName();
            }
        }
        Font font = new Font(resultName, style >= 0 ? style : currentFont.getStyle(), size >= 0 ? size : currentFont.getSize());
        boolean isMac = System.getProperty("os.name", "").toLowerCase(Locale.ENGLISH).startsWith("mac");
        Font fontWithFallback = isMac ? new Font(font.getFamily(), font.getStyle(), font.getSize()) : new StyleContext().getFont(font.getFamily(), font.getStyle(), font.getSize());
        return fontWithFallback instanceof FontUIResource ? fontWithFallback : new FontUIResource(fontWithFallback);
    }

    /**
     * @noinspection ALL
     */
    public JComponent $$$getRootComponent$$$() {
        return taskPanel;
    }

}