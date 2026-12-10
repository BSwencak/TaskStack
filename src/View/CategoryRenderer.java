package View;

import Controller.CategoryCntl;
import Model.Category;

import javax.swing.*;
import java.awt.*;

public class CategoryRenderer extends DefaultListCellRenderer {
    private final CategoryCntl categoryCntl;

    public CategoryRenderer(CategoryCntl categoryCntl) {
        this.categoryCntl = categoryCntl;
    }

    public static Color colorFor(CategoryCntl cntl, Object title) {
        Category cat = (title == null) ? null : cntl.getCategory(title.toString());
        return (cat != null && cat.getColor() != null) ? cat.getColor() : Color.WHITE;
    }

    public static Color textColorFor(Color c) {
        double lum = (0.299 * c.getRed() + 0.587 * c.getGreen() + 0.114 * c.getBlue()) / 255;
        return lum > 0.5 ? Color.BLACK : Color.WHITE;
    }

    @Override
    public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
        super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
        Color color = colorFor(categoryCntl, value);
        setOpaque(true);
        setBackground(isSelected && index >= 0 ? color.darker() : color);
        setForeground(textColorFor(color));
        return this;
    }

    @Override
    public Dimension getPreferredSize() {
        Dimension d = super.getPreferredSize();
        d.height = Math.max(d.height, getFontMetrics(getFont()).getHeight() + 2);
        return d;
    }
}