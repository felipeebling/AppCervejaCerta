import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import net.miginfocom.swing.MigLayout;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class TelaPerfil extends JPanel {

	private static final long serialVersionUID = 1L;
	private Usuario usuario;
	private JTextField txNome;
	private JTextField txEmail;
	private JTextField txNovaSenha;
	/**
	 * Create the panel.
	 */
	public TelaPerfil(Usuario us) {
		usuario = us;
		createContents();
		
		
		
		}
	
		public void  createContents() {
			setBackground(new Color(255, 248, 231));
			setLayout(new MigLayout("", "[][grow]", "[][][][][]"));
			
			JLabel lblNewLabel = new JLabel("Nome:");
			add(lblNewLabel, "cell 0 0,alignx trailing");
			
			txNome = new JTextField();
			add(txNome, "cell 1 0,growx");
			txNome.setColumns(10);
			
			JLabel lblEmail = new JLabel("Email: ");
			add(lblEmail, "cell 0 1,alignx trailing");
			
			txEmail = new JTextField();
			txEmail.setColumns(10);
			add(txEmail, "cell 1 1,growx");
			
			JLabel lblNovaSenha = new JLabel("Nova Senha: ");
			add(lblNovaSenha, "cell 0 2,alignx trailing");
			
			txNovaSenha = new JTextField();
			txNovaSenha.setColumns(10);
			add(txNovaSenha, "cell 1 2,growx");
			
			JButton btnNewButton = new JButton("Salvar alteracoes");
			btnNewButton.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
				alterar();	
				
				}
			});
			btnNewButton.setBackground(new Color(92, 58, 30));
			btnNewButton.setForeground(new Color(255, 255, 255));
			btnNewButton.setContentAreaFilled(false);
			btnNewButton.setOpaque(true);
			add(btnNewButton,"flowx,cell 1 4,alignx center,w 150!");
			
			txNome.setText(usuario.getNome());
			txEmail.setText(usuario.getEmail());
			
		}

			public void alterar() {
				UsuarioDAO dao = new UsuarioDAO();
				usuario.setEmail(txEmail.getText().trim().toLowerCase());
				usuario.setNome(txNome.getText().trim());
				usuario.setSenha(txNovaSenha.getText().trim());
				
				if(!dao.alteraUsuario(usuario)) {
					
					JOptionPane.showMessageDialog(null, "Usuario ficou Alterado🍻");
					txNome.setText(usuario.getNome());
					txEmail.setText(usuario.getEmail());
				}else {
					JOptionPane.showMessageDialog(null, "Ocorreu erro ao Alterar");
				}
				
			
		}
}
