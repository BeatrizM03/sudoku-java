package br.com.dio.ui.custom.panel;

import br.com.dio.ui.custom.input.NumberText;

import javax.swing.*;
import java.util.List; // <- usar java.util.List e não java.awt.List

public class SudokuSector extends JPanel {

    public SudokuSector(List<NumberText> fields) {
        setLayout(new java.awt.GridLayout(3, 3)); // exemplo de layout 3x3
        fields.forEach(this::add); // adiciona cada NumberText no painel
    }
}
