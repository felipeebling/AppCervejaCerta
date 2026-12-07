import javax.swing.JPanel;
import net.miginfocom.swing.MigLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class TelaCadastro extends JPanel {

	private static final long serialVersionUID = 1L;
	private JLabel lblNewLabel;
	private JTextField txtNome;
	private JLabel lblNewLabel_1;
	private JTextField txtEmail;
	private JLabel lblNewLabel_2;
	private JTextField txtSenha;
	private JButton btCadastrarUsuario;

	/**
	 * Create the panel.
	 */
	
	public void cadastro() {
		
		if(txtEmail.getText().isEmpty() ||  txtSenha.getText().isEmpty()  ||  txtNome.getText().isEmpty()) {
			JOptionPane.showMessageDialog (null, "Precha os campos, ou voce ja bebeu?");
		}else {
			
			
			Usuario u = new Usuario(
					txtNome.getText().trim()
				   ,txtEmail.getText().toLowerCase()
				   ,txtSenha.getText().trim());
			UsuarioDAO ud = new UsuarioDAO();
			if(ud.adicionar(u)) 
				JOptionPane.showMessageDialog (null, "Usuario cadastrado!!");
			else
				JOptionPane.showMessageDialog (null, "Erro ao cadastrar!!!!!");
			
			TelaLogin login = new TelaLogin();
			login.setVisible(true);
			
		}
		
		
		
		
	}
	public TelaCadastro() {

		createContents();
	}
	private void createContents() {
		setLayout(new MigLayout("", "[grow][grow][grow]", "[][][][][][][][][]"));
		
		this.lblNewLabel = new JLabel("Digite seu nome:");
		add(this.lblNewLabel, "cell 1 2");
		
		this.txtNome = new JTextField();
		add(this.txtNome, "cell 1 3,growx");
		this.txtNome.setColumns(10);
		
		this.lblNewLabel_2 = new JLabel("Digite seu email:");
		add(this.lblNewLabel_2, "cell 1 4");
		
		this.txtEmail = new JTextField();
		add(this.txtEmail, "cell 1 5,growx");
		this.txtEmail.setColumns(10);
		
		this.lblNewLabel_1 = new JLabel("Digite sua senha:");
		add(this.lblNewLabel_1, "cell 1 6");
		
		this.txtSenha = new JTextField();
		add(this.txtSenha, "cell 1 7,growx");
		this.txtSenha.setColumns(10);
		
		this.btCadastrarUsuario = new JButton("Cadastrar");
		btCadastrarUsuario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cadastro();
				
				
			
			}
		});
		add(this.btCadastrarUsuario, "cell 1 8,alignx center");
	}
	

}
