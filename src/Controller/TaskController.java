package Controller;

import Model.*;
import View.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;


public class TaskController implements ActionListener {
    private TaskList taskList;
    private TaskUI taskUI;
    private TaskListUI taskListUI;
    private TaskTableModel taskTableModel;
    private boolean creatingNewTask;
    private PersistenceCntl persistenceCntl;
    private boolean showCompleted = true;
    private CategoryCntl categoryCntl;
    private List<String> deletedCategories = new ArrayList<>();
    private HashMap<String, String> editingCategories = new HashMap<>();
    private HashMap<String, Color> editingCategoriesColor = new HashMap<>();
    private HashMap<String, Color> newCategories = new HashMap<>();


    public TaskController() {
        persistenceCntl = new PersistenceCntl();
        this.categoryCntl = new CategoryCntl();
        taskList = persistenceCntl.readTaskList();

        if(taskList == null){
            taskList = new TaskList();
        }

        if (taskList.getCategories() != null && !taskList.getCategories().isEmpty()){
            categoryCntl.setCategoryMap(taskList.getCategories());
        }

        taskTableModel = new TaskTableModel(taskList.getTaskList());

        taskListUI = new TaskListUI(this);
        taskListUI.initComponents();
        taskListUI.setVisible(true);

        addALButtons();
    }

    public CategoryCntl getCategoryCntl() {
        return categoryCntl;
    }

    private void clearStagedCategories(){
        newCategories.clear();
        deletedCategories.clear();
        editingCategories.clear();
        editingCategoriesColor.clear();
    }

    public void addALButtons() {
        taskListUI.newButton.addActionListener(this);
        taskListUI.exitButton.addActionListener(this);
        taskListUI.deleteButton.addActionListener(this);
        taskListUI.showCompletedButton.addActionListener(this);
        taskListUI.categoryFilterBox.addActionListener(this);
    }

    public ArrayList<Task> getTaskList(){
        return taskList.getTaskList();
    }

    public TaskList getTaskListObject() {
        return taskList;
    }

    public void saveData(){
        taskList.setCategories(categoryCntl.getCategoryMap());
        persistenceCntl.writeTaskList(taskList);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        Object obj = e.getSource();
        if(obj == taskListUI.exitButton){
            saveData();

            System.exit(0);
        }

        if (obj == taskListUI.newButton) {
            taskUI = new TaskUI(this);

            taskUI.backButton.addActionListener(this);
            taskUI.saveButton.addActionListener(this);
            taskUI.deleteButton.addActionListener(this);
            taskUI.addCategoryButton.addActionListener(this);
            taskUI.deleteCategoryButton.setVisible(false);
            taskUI.editCategoryButton.setVisible(false);
            creatingNewTask = true;
            taskListUI.setVisible(false);
            taskUI.setVisible(true);
        }

        if(obj == taskListUI.deleteButton){
            taskListUI.helpDelete();

            int row = taskListUI.getSelectedRow();
            if(row >= 0){
                taskList.getTaskList().remove(row);
                taskTableModel.fireTableDataChanged();
            }
        }

        if (obj == taskListUI.showCompletedButton){
            showCompleted = !showCompleted;

            if(showCompleted){
                taskListUI.showCompletedButton.setText("Hide Completed");
            }else{
                taskListUI.showCompletedButton.setText("Show Completed");
            }

            taskTableModel.setShowCompleted(showCompleted);
            taskTableModel.fireTableDataChanged();

        }

        if (obj == taskListUI.categoryFilterBox){
            taskListUI.helpDelete();
            String chosenCategory = (String) taskListUI.categoryFilterBox.getSelectedItem();
            taskTableModel.setSelectedCategory(chosenCategory);
            taskTableModel.fireTableDataChanged();
        }

        if(taskUI != null){
            if(obj == taskUI.backButton){
                taskUI.dispose();
                taskListUI.setupCategoryDropdown();
                taskListUI.refreshCategoryFilter();
                taskListUI.setVisible(true);
            }

            if(obj == taskUI.deleteButton){
                taskUI.helpDelete();
                if (creatingNewTask) {
                    return;
                }
                int index = taskUI.getCurrentSelectedRow();
                taskList.getTaskList().remove(index);
                taskTableModel.fireTableDataChanged();
                taskUI.dispose();
                taskListUI.setVisible(true);
            }

            if(obj == taskUI.addCategoryButton){
                String newCategory = (String) JOptionPane.showInputDialog(taskUI, "Enter new category name: ", "New Category", JOptionPane.PLAIN_MESSAGE,null,null,"");
                Color newColor  = JColorChooser.showDialog(taskUI, "Choose category color: ", Color.WHITE);

                if (newCategory != null && !newCategory.isEmpty() && !categoryCntl.getCategoryMap().containsKey(newCategory)) {
                    newCategory = newCategory.trim();
                    if (newColor == null){
                        newColor = Color.WHITE;
                    }
                    newCategories.put(newCategory, newColor);
                    taskUI.addAndSelectCategory(newCategory, newColor);
                }
            }

            if (obj == taskUI.deleteCategoryButton){
                String selectedCategory = taskUI.getTaskCategory();
                if (selectedCategory != null && !selectedCategory.isEmpty()) {
                    int confirm = JOptionPane.showConfirmDialog(taskUI, "Delete category \""+ selectedCategory+"\"?", "Delete Category", JOptionPane.YES_NO_OPTION);
                    if (confirm ==  JOptionPane.YES_OPTION) {
                        taskUI.removeCategoryFromDropdown(selectedCategory);
                        if (newCategories.remove(selectedCategory) == null) {
                            deletedCategories.add(selectedCategory);
                        }

                    }
                }
            }

            if (obj == taskUI.editCategoryButton){
                String selectedCategory = taskUI.getTaskCategory();
                Color selCatColor = taskUI.getTaskColor();
                if (selectedCategory != null && !selectedCategory.isEmpty()) {
                    String editCategory = (String) JOptionPane.showInputDialog(taskUI, "Edit category name: ", "Edit Category", JOptionPane.PLAIN_MESSAGE,null,null,selectedCategory);

                    if (editCategory != null && !editCategory.trim().isEmpty()) {
                        editCategory = editCategory.trim();
                        boolean nameChanged = !editCategory.equals(selectedCategory);

                        if (nameChanged && categoryCntl.getCategoryMap().containsKey(editCategory)) {
                            JOptionPane.showMessageDialog(taskUI, "That category name already exists.", "Duplicate Category", JOptionPane.WARNING_MESSAGE);
                            return;
                        }

                        Color editColor = JColorChooser.showDialog(taskUI, "Choose category color: ", selCatColor);
                        if (editColor == null) {
                            editColor = selCatColor;
                        }

                        editingCategories.put(selectedCategory, editCategory);
                        editingCategoriesColor.put(editCategory, editColor);
                        taskUI.editCategoryFromDropdown(selectedCategory, editCategory, editColor);
                    }
                }

            }

            if(obj == taskUI.saveButton){
                String title = taskUI.getTaskTitle();
                if(title == null || title.trim().isEmpty()){
                    JOptionPane.showMessageDialog(taskUI, "Task MUST have a title to be saved.", "Missing Title", JOptionPane.WARNING_MESSAGE);
                    return;
                }else if (creatingNewTask){

                    Task task = new Task();

                    task.setTitle(taskUI.getTaskTitle());
                    task.setSubtitle(taskUI.getTaskSubtitle());
                    task.setDueDate(taskUI.getTaskDueDate());
                    task.setPriority(taskUI.getTaskPriority());
                    task.setCategory(taskUI.getTaskCategory());
                    task.setCompleted(taskUI.isCompleted());

                    taskList.getTaskList().add(task);

                    creatingNewTask = false;

                } else {
                    int index = taskUI.getCurrentSelectedRow();

                    Task task = taskList.getTaskList().get(index);

                    task.setTitle(taskUI.getTaskTitle());
                    task.setSubtitle(taskUI.getTaskSubtitle());
                    task.setDueDate(taskUI.getTaskDueDate());
                    task.setPriority(taskUI.getTaskPriority());
                    task.setCategory(taskUI.getTaskCategory());
                    task.setCompleted(taskUI.isCompleted());
                }
                for (String category : deletedCategories) {
                    categoryCntl.removeCategory(category);
                }

                for (HashMap.Entry<String,String> entry : editingCategories.entrySet()) {
                    String selectedCategory =  entry.getKey();
                    String editCategory = entry.getValue();
                    Color editColor = editingCategoriesColor.get(editCategory);

                    for (Task task : taskList.getTaskList()) {
                        if (selectedCategory.equals(task.getCategory())) {
                            task.setCategory(editCategory);
                        }
                    }
                    categoryCntl.updateCategory(selectedCategory, editCategory, editColor);

                }

                for (HashMap.Entry<String, Color> entry : newCategories.entrySet()) {
                    String newCategory = entry.getKey();
                    Color newColor = entry.getValue();
                    categoryCntl.addCategory(new Category(newCategory,newColor));
                }

                clearStagedCategories();

                taskTableModel.fireTableDataChanged();

                taskUI.dispose();
                taskListUI.setupCategoryDropdown();
                taskListUI.refreshCategoryFilter();
                taskListUI.setVisible(true);
            }
        }
    }

    public TaskTableModel getTaskTableModel(){
        return taskTableModel;
    }

    public void getTaskDetailUI(int selectedRow){
        if (taskList.getTaskList().isEmpty()){
            return;
        }

        taskUI = new TaskUI(this,selectedRow);

        taskUI.backButton.addActionListener(this);
        taskUI.saveButton.addActionListener(this);
        taskUI.deleteButton.addActionListener(this);
        taskUI.deleteCategoryButton.addActionListener(this);
        taskUI.editCategoryButton.addActionListener(this);
        taskUI.addCategoryButton.addActionListener(this);

        taskListUI.setVisible(false);
        taskUI.setVisible(true);
    }

    public Task getTask(int index){
        return taskList.getTaskList().get(index);
    }

}