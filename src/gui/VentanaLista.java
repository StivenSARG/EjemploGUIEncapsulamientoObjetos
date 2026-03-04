package gui;

import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.JLabel;

public class VentanaLista extends JFrame {

    private JTextArea txtArea;

    public VentanaLista(String contenido) {
        setTitle("Lista de Estudiantes");
        setSize(659, 500);
        getContentPane().setLayout(null);
        setLocationRelativeTo(null);
        iniciarComponentes(contenido);
    }

    private void iniciarComponentes(String contenido) {

        JLabel lblTitulo = new JLabel("LISTA DE ESTUDIANTES");
        lblTitulo.setFont(new Font("Verdana", Font.BOLD, 20));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBounds(10, 15, 620, 40);

        txtArea = new JTextArea();
        txtArea.setEditable(false);
        txtArea.setFont(new Font("Tahoma", Font.PLAIN, 13));
        txtArea.setText(contenido);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(20, 70, 600, 370);
        scrollPane.setViewportView(txtArea);

        add(lblTitulo);
        add(scrollPane);
    }
}