package vista;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import entidad.Alumno;
import model.AlumnoModel;
import util.ValidateUtil;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class FrmRegistroAlumno extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtNombre;
	private JTextField txtApellidos;
	private JTextField txtDni;
	private JTextField txtEmail;
	private JTextField txtFechaNacimiento;
	private JTextField txtColegio;
	private JTextField txtEstado;
	private JButton btnRegistrar;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FrmRegistroAlumno frame = new FrmRegistroAlumno();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public FrmRegistroAlumno() {
		setTitle("Jorge Jacinto");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 698, 520);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblTitulo = new JLabel("Registra Alumno");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblTitulo.setBounds(10, 30, 680, 34);
		contentPane.add(lblTitulo);
		
		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setBounds(62, 90, 152, 14);
		contentPane.add(lblNombre);
		
		txtNombre = new JTextField();
		txtNombre.setBounds(247, 87, 282, 20);
		contentPane.add(txtNombre);
		
		JLabel lblApellidos = new JLabel("Apellidos");
		lblApellidos.setBounds(62, 120, 152, 14);
		contentPane.add(lblApellidos);
		
		txtApellidos = new JTextField();
		txtApellidos.setBounds(247, 117, 282, 20);
		contentPane.add(txtApellidos);
		
		JLabel lblDNI = new JLabel("DNI");
		lblDNI.setBounds(62, 150, 152, 14);
		contentPane.add(lblDNI);
		
		txtDni = new JTextField();
		txtDni.setBounds(247, 147, 282, 20);
		contentPane.add(txtDni);
		
		JLabel lblEmail = new JLabel("Email");
		lblEmail.setBounds(62, 180, 152, 14);
		contentPane.add(lblEmail);
		
		txtEmail = new JTextField();
		txtEmail.setBounds(247, 177, 282, 20);
		contentPane.add(txtEmail);
		
		JLabel lblFechanacimiento = new JLabel("FechaNacimiento");
		lblFechanacimiento.setBounds(62, 210, 152, 14);
		contentPane.add(lblFechanacimiento);
		
		txtFechaNacimiento = new JTextField();
		txtFechaNacimiento.setBounds(247, 207, 282, 20);
		contentPane.add(txtFechaNacimiento);
		
		JLabel lblColegio = new JLabel("Colegio");
		lblColegio.setBounds(62, 240, 152, 14);
		contentPane.add(lblColegio);
		
		txtColegio = new JTextField();
		txtColegio.setBounds(247, 237, 282, 20);
		contentPane.add(txtColegio);
		
		JLabel lblEstado = new JLabel("Estado (0 o 1)");
		lblEstado.setBounds(62, 270, 152, 14);
		contentPane.add(lblEstado);
		
		txtEstado = new JTextField();
		txtEstado.setBounds(247, 267, 282, 20);
		contentPane.add(txtEstado);
		
		btnRegistrar = new JButton("Registrar");
		btnRegistrar.addActionListener(this);
		btnRegistrar.setBounds(291, 330, 89, 23);
		contentPane.add(btnRegistrar);

	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnRegistrar) {
			do_btnRegistrar_actionPerformed(e);
		}
	}

	protected void do_btnRegistrar_actionPerformed(ActionEvent e) {
		
		String nombre = txtNombre.getText().trim();
		String apellidos = txtApellidos.getText().trim();
		String dni = txtDni.getText().trim();
		String email = txtEmail.getText().trim();
		String fechaNacimiento = txtFechaNacimiento.getText().trim();
		String colegio = txtColegio.getText().trim();
		String estadoTxt = txtEstado.getText().trim();
		
		if (nombre.matches(ValidateUtil.TEXTO_45) == false) {
			JOptionPane.showMessageDialog(this, "Nombre inválido");
			return;
		}
		if (apellidos.matches(ValidateUtil.TEXTO_45) == false) {
			JOptionPane.showMessageDialog(this, "Apellidos inválidos");
			return;
		}
		if (dni.matches(ValidateUtil.DNI) == false) {
			JOptionPane.showMessageDialog(this, "DNI inválido");
			return;
		}
		if (email.matches(ValidateUtil.EMAIL) == false) {
			JOptionPane.showMessageDialog(this, "Email inválido");
			return;
		}
		if (fechaNacimiento.matches(ValidateUtil.FECHA) == false) {
			JOptionPane.showMessageDialog(this,"Fecha inválida");
			return;
		}
		if (estadoTxt.matches(ValidateUtil.ESTADO) == false) {
			JOptionPane.showMessageDialog(this,"Estado debe ser 0 o 1");
			return;
		}
		
		Alumno obj = new Alumno();
		obj.setNombres(nombre);
		obj.setApellidos(apellidos);
		obj.setDni(dni);
		obj.setEmail(email);
		obj.setFechaNacimiento(fechaNacimiento);
		obj.setColegio(colegio);
		obj.setEstado(Integer.parseInt(estadoTxt));
		
		AlumnoModel model = new AlumnoModel();
		int salida = model.insertaAlumno(obj);
		
		if (salida > 0) {
			JOptionPane.showMessageDialog(this, "Alumno registrado correctamente");
		} else {
			JOptionPane.showMessageDialog(this, "Error al registrar el alumno");
		}
	}
}