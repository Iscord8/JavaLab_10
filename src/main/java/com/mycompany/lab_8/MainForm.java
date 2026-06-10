package com.mycompany.lab_8;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MainForm extends JFrame {
    private JTable jTable1;
    private DefaultTableModel tableModel;
    private JTextField jTextField1;
    private JButton jButton1;
    private JButton jButton2;
    private JButton jButton3;

    private List<Category> allCategories;

    static class Category {
        int id;
        String title;
        String description;

        Category(int id, String title, String description) {
            this.id = id;
            this.title = title;
            this.description = description;
        }
    }

    public MainForm() {
        setTitle("Лабораторна робота №8 - Робота з ShopDB");
        setSize(750, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        allCategories = new ArrayList<>();
        allCategories.add(new Category(1, "Електроінструменти", "Дрилі, болгарки, перфоратори та шуруповерти"));
        allCategories.add(new Category(2, "Ручний інструмент", "Викрутки, молотки, ключi, плоскогубцi та сокири"));
        allCategories.add(new Category(3, "Вимірювальні прилади", "Рулетки, лазерні рівні, штангенциркулі"));
        allCategories.add(new Category(4, "Садова техніка", "Газонокосарки, тримери, ланцюгові пили"));
        allCategories.add(new Category(5, "Зварювальне обладнання", "Інвертори, зварювальні маски, електроди"));

        tableModel = new DefaultTableModel();
        jTable1 = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(jTable1);
        tableModel.setColumnIdentifiers(new Object[]{"ID_Category", "Title", "Description"});

        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

        jButton1 = new JButton("Завантажити дані");
        jTextField1 = new JTextField(15);
        jButton2 = new JButton("Пошук");
        jButton3 = new JButton("Сортувати за назвою");

        controlPanel.add(jButton1);
        controlPanel.add(new JLabel("Пошук за описом:"));
        controlPanel.add(jTextField1);
        controlPanel.add(jButton2);
        controlPanel.add(jButton3);

        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);

        jButton1.addActionListener(e -> {
            displayData(allCategories);
        });
        
        jButton2.addActionListener(e -> {
            String searchText = jTextField1.getText().trim().toLowerCase();
            List<Category> filtered = new ArrayList<>();
            for (Category c : allCategories) {
                if (c.description.toLowerCase().contains(searchText)) {
                    filtered.add(c);
                }
            }
            displayData(filtered);
        });

        jButton3.addActionListener(e -> {
            List<Category> sorted = new ArrayList<>(allCategories);
            Collections.sort(sorted, (c1, c2) -> c1.title.compareToIgnoreCase(c2.title));
            displayData(sorted);
        });
    }

    private void displayData(List<Category> list) {
        tableModel.setRowCount(0);
        for (Category c : list) {
            tableModel.addRow(new Object[]{c.id, c.title, c.description});
        }
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            MainForm form = new MainForm();
            form.setVisible(true);
        });
    }
}