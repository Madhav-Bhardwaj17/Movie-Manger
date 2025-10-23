package com.moviemanager.ui;

import javax.swing.*;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import com.moviemanager.theme.Theme;
import com.moviemanager.theme.RoundedBorder;

public class ButtonRenderer extends JButton implements TableCellRenderer {

    public ButtonRenderer() {
        setOpaque(true);
        setContentAreaFilled(true);
        setBorder(new RoundedBorder(6));
        setForeground(Theme.PRIMARY_TEXT);
        setFont(Theme.PLAIN_FONT);
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        setText((value == null) ? "" : value.toString());
        if (isSelected) {
            setBackground(table.getSelectionBackground());
        } else {
            setBackground(Theme.ACCENT_ORANGE);
        }
        return this;
    }
}
