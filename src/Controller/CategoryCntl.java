package Controller;
import Model.Category;

import java.awt.*;
import java.util.Collection;
import java.util.HashMap;

public class CategoryCntl {

    private HashMap<String, Category> categories;

    public CategoryCntl() {
        categories = new HashMap<>();
        createTestCategories();
        if (!this.categories.containsKey("")){
            addCategory(new Category("", Color.WHITE));
        }
    }

    public HashMap<String, Category> getCategoryMap(){
        return categories;
    }

    public void setCategoryMap(HashMap<String, Category> serCategories){
        if (serCategories != null && !serCategories.isEmpty()){
            this.categories = serCategories;
        }
        if(!this .categories.containsKey("")){
            addCategory(new Category("", Color.WHITE));
        }
    }

    private void createTestCategories() {
        addCategory(new Category("Math", Color.BLUE));
        addCategory(new Category("Science", Color.GREEN));
    }

    public void addCategory(Category category) {
        categories.put(category.getTitle(), category);
    }

    public Category getCategory(String title) {
        return categories.get(title);
    }

    public void removeCategory(String title) {
        categories.remove(title);
    }

    public Collection<Category> getCategories() {
        return categories.values();
    }

    public void updateCategory(String oldTitle, String newTitle, Color newColor) {
        removeCategory(oldTitle);
        addCategory(new Category(newTitle,newColor));
    }

}
