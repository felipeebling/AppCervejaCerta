import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import net.miginfocom.swing.MigLayout;

public class TelaCadastro extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblNewLabel;
	private JTextField txtNome;
	private JLabel lblNewLabel_1;
	private JTextField txtEmail;
	private JLabel lblNewLabel_2;
	private JTextField txtSenha;
	private JButton btCadastrarUsuario;
	private JButton btCadastrarUsuario_1; 

	public void cadastro() {
		if (txtEmail.getText().isEmpty() || txtSenha.getText().isEmpty() || txtNome.getText().isEmpty()) {
			JOptionPane.showMessageDialog(null, "Precha os campos, ou voce ja bebeu?");
		} else {
			Usuario u = new Usuario(
					txtNome.getText().trim(),
					txtEmail.getText().trim().toLowerCase(),
					txtSenha.getText().trim());
			UsuarioDAO ud = new UsuarioDAO();

			if (ud.adicionar(u)) {
				JOptionPane.showMessageDialog(null, "Usuario cadastrado!!");
				TelaPrincipal tlPrincipal = new TelaPrincipal(u);
				tlPrincipal.setLocationRelativeTo(null);
				tlPrincipal.setVisible(true);
				dispose();
			} else {
				JOptionPane.showMessageDialog(null, "Erro ao cadastrar!!!!!");
			}
		}
	}

	public TelaCadastro() {
		createContents();
	}

	private void createContents() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(200, 200, 450, 400);
		this.contentPane = new JPanel();
		this.contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(this.contentPane);
		this.contentPane.setBackground(new Color(255, 248, 231));
		this.contentPane.setLayout(new MigLayout("", "[grow][grow][grow]", "[][][][][][][][][][]"));

		this.lblNewLabel = new JLabel("Digite seu nome:");
		this.contentPane.add(this.lblNewLabel, "cell 1 2");

		this.txtNome = new JTextField();
		this.contentPane.add(this.txtNome, "cell 1 3,growx");
		this.txtNome.setColumns(10);

		this.lblNewLabel_2 = new JLabel("Digite seu email:");
		this.contentPane.add(this.lblNewLabel_2, "cell 1 4");

		this.txtEmail = new JTextField();
		this.contentPane.add(this.txtEmail, "cell 1 5,growx");
		this.txtEmail.setColumns(10);

		this.lblNewLabel_1 = new JLabel("Digite sua senha:");
		this.contentPane.add(this.lblNewLabel_1, "cell 1 6");

		this.txtSenha = new JTextField();
		this.contentPane.add(this.txtSenha, "cell 1 7,growx");
		this.txtSenha.setColumns(10);

		this.btCadastrarUsuario = new JButton("Cadastrar");
		this.btCadastrarUsuario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cadastro();
			}
		});
		this.btCadastrarUsuario.setBackground(new Color(92, 58, 30));
		this.btCadastrarUsuario.setForeground(new Color(255, 255, 255));
		this.btCadastrarUsuario.setContentAreaFilled(false);
		this.btCadastrarUsuario.setOpaque(true);
		this.contentPane.add(this.btCadastrarUsuario,"cell 1 8,alignx center,w 150!");

		this.btCadastrarUsuario_1 = new JButton("Voltar");
		this.btCadastrarUsuario_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TelaLogin tela = new TelaLogin();
				tela.setLocationRelativeTo(null);
				tela.setVisible(true);
				dispose();
			}
		});
		this.btCadastrarUsuario_1.setBackground(new Color(92, 58, 30));
		this.btCadastrarUsuario_1.setForeground(new Color(255, 255, 255));
		this.btCadastrarUsuario_1.setContentAreaFilled(false);
		this.btCadastrarUsuario_1.setOpaque(true);
		this.contentPane.add(this.btCadastrarUsuario_1,"cell 1 9,alignx center,w 150!");
	}
}