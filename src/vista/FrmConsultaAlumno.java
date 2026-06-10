package vista;

import java.awt.EventQueue;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import entidad.Alumno;
import model.AlumnoModel;
import util.ValidateUtil;

import java.awt.event.*;
import java.util.List;

public class FrmConsultaAlumno extends JFrame implements ActionListener, KeyListener {

    private JPanel contentPane;

    private JTextField txtNombre;
    private JTextField txtDni;

    private JTable table;

    private JButton btnFiltrar;
    private JButton btnCancelar;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                FrmConsultaAlumno frame = new FrmConsultaAlumno();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public FrmConsultaAlumno() {

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 844, 462);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitulo = new JLabel("Consulta sobre Alumno");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(lblTitulo.getFont().deriveFont(18f));
        lblTitulo.setBounds(10, 11, 808, 50);
        contentPane.add(lblTitulo);

        JLabel lblNombre = new JLabel("Nombre");
        lblNombre.setBounds(34, 72, 75, 14);
        contentPane.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(119, 69, 150, 20);
        contentPane.add(txtNombre);

        JLabel lblDni = new JLabel("DNI");
        lblDni.setBounds(34, 113, 75, 14);
        contentPane.add(lblDni);

        txtDni = new JTextField();
        txtDni.setBounds(119, 110, 150, 20);
        contentPane.add(txtDni);

        btnFiltrar = new JButton("Filtrar");
        btnFiltrar.addActionListener(this);
        btnFiltrar.setBounds(308, 155, 89, 23);
        contentPane.add(btnFiltrar);

        btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(this);
        btnCancelar.setBounds(407, 155, 89, 23);
        contentPane.add(btnCancelar);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(34, 189, 765, 206);
        contentPane.add(scrollPane);

        table = new JTable();
        table.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] {
                "ID", "Nombres", "Apellidos", "DNI", "Email", "Colegio", "Estado"
            }
        ));

        scrollPane.setViewportView(table);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnFiltrar) {
            filtrar();
        }

        if (e.getSource() == btnCancelar) {
            limpiar();
        }
    }

    private void filtrar() {

        String nombre = txtNombre.getText().trim();
        String dni = txtDni.getText().trim();

        // VALIDACIÓN DNI
        if (!dni.isEmpty() && !dni.matches(ValidateUtil.DNI)) {
            JOptionPane.showMessageDialog(this, "DNI inválido");
            return;
        }

        AlumnoModel model = new AlumnoModel();

        // SOLO 2 CAMPOS (cumple examen)
        List<Alumno> lista = model.listaAlumno(nombre, dni);

        DefaultTableModel dt = (DefaultTableModel) table.getModel();
        dt.setRowCount(0);

        for (Alumno a : lista) {
            Object[] row = {
                a.getIdAlumno(),
                a.getNombres(),
                a.getApellidos(),
                a.getDni(),
                a.getEmail(),
                a.getColegio(),
                a.getEstado()
            };
            dt.addRow(row);
        }
    }

    private void limpiar() {

        txtNombre.setText("");
        txtDni.setText("");

        DefaultTableModel dt = (DefaultTableModel) table.getModel();
        dt.setRowCount(0);
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {}

    @Override
    public void keyReleased(KeyEvent e) {}

    protected void do_txtDni_keyReleased(KeyEvent e) {}
}