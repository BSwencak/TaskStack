package Model;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;

public class TaskTableModel extends AbstractTableModel {
    private String[] columnNames = {"Title", "Subtitle", "Due Date", "Priority", "Category","Completion"};
    private ArrayList<Task> taskList;
    private boolean showCompleted = true;
    private String selectedCategory = "All";

    public void setShowCompleted(boolean showCompleted) {
        this.showCompleted = showCompleted;
    }

    public void setSelectedCategory(String category) {
        this.selectedCategory = (category != null) ? category : "All";
    }

    private ArrayList<Task> getVisibleTasks() {
        ArrayList<Task> visibleTasks = new ArrayList<>();

        for (Task task : taskList) {
            boolean matchesCompleted = showCompleted || !task.isCompleted();
            boolean matchesCategory = selectedCategory.equals("All") || (task.getCategory() != null && task.getCategory().equals(selectedCategory));

            if(matchesCompleted && matchesCategory){
                visibleTasks.add(task);
            }
        }
        return visibleTasks;
    }

    public TaskTableModel(ArrayList<Task> newTaskList) {
        taskList = newTaskList;
    }
    @Override
    public int getRowCount() {
        return getVisibleTasks().size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int col) {
        return columnNames[col];
    }

    @Override
    public Class<?> getColumnClass(int col) {
        if (col == 5) {
            return Boolean.class;
        }
        return String.class;
    }

    @Override
    public boolean isCellEditable(int row, int col) {
        return col == 3 || col == 4 || col == 5;
    }

    @Override
    public void setValueAt(Object value, int row, int col) {
        if (col == 3){
            getVisibleTasks().get(row).setPriority(value.toString());
        }
        if (col == 4) {
            getVisibleTasks().get(row).setCategory(value.toString());
        }
        if (col == 5) {
            getVisibleTasks().get(row).setCompleted((Boolean)value);
        }

        fireTableCellUpdated(row, col);
    }

    public Object getValueAt(int row, int col){
        switch(col){
            case 0: return (Object) getVisibleTasks().get(row).getTitle();
            case 1: return (Object) getVisibleTasks().get(row).getSubtitle();
            case 2: return (Object) getVisibleTasks().get(row).getDueDate();
            case 3: return (Object) getVisibleTasks().get(row).getPriority();
            case 4: return (Object) getVisibleTasks().get(row).getCategory();
            case 5: return (Object) getVisibleTasks().get(row).isCompleted();
            default: return null;
        }
    }
}
