import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import net.miginfocom.swing.MigLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import javax.swing.UIManager;

public class TelaLogin extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblNewLabel;
	private JTextField txtEmail;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_2;
	private JTextField txtSenha;
	private JButton btLogin;
	private JButton btCadastro;
	private JLabel lblNewLabel_3;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TelaLogin frame = new TelaLogin();
					frame.setVisible(true);
					frame.setLocationRelativeTo(null);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	
	public void Loguin(){
		UsuarioDAO ud = new UsuarioDAO();
		
		
		 if(txtEmail.getText().isEmpty() || txtSenha.getText().isEmpty()) {
			JOptionPane.showMessageDialog(null, "ta bebado e esqueceu de completar!!");
		 }else{
			 
			 Usuario u = ud.login(txtEmail.getText().trim().toLowerCase(), txtSenha.getText());
			 
			 if	(u == null) {
				 JOptionPane.showMessageDialog(null, "Não encontramos seu cadastro, verifique email e senha");
			 }else {
				 JOptionPane.showMessageDialog(null, "Alcolotra não mais anônimo");
				  TelaPrincipal tPrincipal = new TelaPrincipal(u);
				   tPrincipal.setVisible(true);
				   dispose();
				 
			 }
			 
		 }
		  
		 
		
	}
	public TelaLogin() {

		createContents();
	}
	private void createContents() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(200, 200, 450, 400);
		this.contentPane = new JPanel();
		this.contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(this.contentPane);
		this.contentPane.setBackground(new Color(255, 248, 231));
		this.contentPane.setLayout(new MigLayout("", "[grow]", "[][][][][][][][]"));
		
		lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon(TelaLogin.class.getResource("/Imagens/logo_login.png")));
		contentPane.add(lblNewLabel_3, "cell 0 0 1 2,alignx center");
		
		this.lblNewLabel = new JLabel("Bem vindo !");
		this.contentPane.add(this.lblNewLabel, "cell 0 2,alignx center");
		
		this.lblNewLabel_1 = new JLabel("Digite seu email: ");
		this.contentPane.add(this.lblNewLabel_1, "cell 0 3");
		
		this.txtEmail = new JTextField();
		this.contentPane.add(this.txtEmail, "cell 0 4,growx");
		this.txtEmail.setColumns(10);
		
		this.lblNewLabel_2 = new JLabel("Digite sua senha:");
		this.contentPane.add(this.lblNewLabel_2, "cell 0 5");
		
		this.txtSenha = new JTextField();
		this.contentPane.add(this.txtSenha, "cell 0 6,growx");
		this.txtSenha.setColumns(10);
		
		this.btLogin = new JButton("Logar");
		btLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Loguin();
			} 
		});
		this.btLogin.setBackground(new Color(92, 58, 30));
		this.btLogin.setForeground(new Color(255, 255, 255));
		this.btLogin.setContentAreaFilled(false);
		this.btLogin.setOpaque(true);
		this.contentPane.add(this.btLogin,"flowx,cell 0 7,alignx center,w 150!");
		
		this.btCadastro = new JButton("Não tenho cadastro");
		this.btCadastro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TelaCadastro tela = new TelaCadastro();
				tela.setLocationRelativeTo(null);
				tela.setVisible(true);
				dispose();
				
			}
		});
		this.btCadastro.setBackground(new Color(92, 58, 30));
		this.btCadastro.setForeground(new Color(255, 255, 255));
		this.btCadastro.setContentAreaFilled(false);
		this.btCadastro.setOpaque(true);
		this.contentPane.add(this.btCadastro,"cell 0 7,w 150!");
	}

}
