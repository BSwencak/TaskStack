package Controller;
import Model.Category;

import java.util.Collection;
import java.util.HashMap;

public class CategoryCntl {

    private HashMap<String, Category> categories;

    public CategoryCntl() {
        categories = new HashMap<>();
        createTestCategories();
        if (!this.categories.containsKey("")){
            addCategory(new Category(""));
        }
    }

    public HashMap<String, Category> getCategoryMap(){
        return categories;
    }

    public void setCategoryMap(HashMap<String, Category> serCategories){
        if (serCategories != null && !serCategories.isEmpty()){
            this.categories = serCategories;
        }
    }

    private void createTestCategories() {
        addCategory(new Category("Math"));
        addCategory(new Category("Science"));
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

    public void updateCategory(String oldTitle, String newTitle) {
        removeCategory(oldTitle);
        addCategory(new Category(newTitle));
    }

}
