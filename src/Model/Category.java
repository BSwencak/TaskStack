package Model;

import java.awt.*;
import java.io.Serializable;

public class Category implements Serializable {

    //Attributes
    private String title;
    private String subtitle;
    private Color color;

    //Constructor

    public Category(String title, String subtitle, Color color) {
        this.title = title;
        this.subtitle = subtitle;
        this.color = color;
    }

    public Category(String title, Color color) {
        this.title = title;
        this.color = color;
    }

    public Category() {
        this.title = "title";
        this.subtitle = "subtitle";
        this.color = Color.WHITE;
    }

    //Getters
    public String getTitle() {return title;}
    public String getSubtitle() {return subtitle;}
    public Color getColor() {return color;}

    //Setters
    public void setTitle(String title) {this.title = title;}
    public void setSubtitle(String subtitle) {this.subtitle = subtitle;}
    public void setColor(Color color) {this.color = color;}

    //To String
    @Override
    public String toString() {
        return "Model.Category {Title: '" + title +  "' , Color: '" + color + "'}";
    }
}
