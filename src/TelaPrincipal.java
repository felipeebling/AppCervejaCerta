import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import net.miginfocom.swing.MigLayout;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import com.jgoodies.forms.factories.DefaultComponentFactory;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;

public class TelaPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private static Usuario usuario;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TelaPrincipal frame = new TelaPrincipal(usuario);
					frame.setVisible(true);
					frame.setLocationRelativeTo(null);
					frame.setSize(600, 600);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public TelaPrincipal(Usuario u) {
		usuario  =  u;
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(200, 200, 400, 400);
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu mnNewMenu = new JMenu("");
		menuBar.add(mnNewMenu);
		
		JMenu mnNewMenu_1 = new JMenu("Degustação");
		mnNewMenu_1.setFont(new Font("Arial", Font.PLAIN, 12));
		menuBar.add(mnNewMenu_1);
		
		JMenuItem btComparar = new JMenuItem("Comparar ");
		mnNewMenu_1.add(btComparar);
		
		JMenuItem BtRegistro = new JMenuItem("Registrar");
		BtRegistro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//elaCadastroCerveja tela = new TelaCadastroCerveja();
		       // tela.setVisible(true);
			}
		});
		
		
		
		BtRegistro.setFont(new Font("Arial", Font.PLAIN, 12));
		mnNewMenu_1.add(BtRegistro);
		
		JMenu mnNewMenu_6 = new JMenu("Minhas Degustacoes");
		mnNewMenu_6.setFont(new Font("Arial", Font.PLAIN, 12));
		menuBar.add(mnNewMenu_6);
		
		JMenuItem btAlterar = new JMenuItem("Alterar");
		mnNewMenu_6.add(btAlterar);
		
		JMenuItem btExcluir = new JMenuItem("Excluir");
		mnNewMenu_6.add(btExcluir);
		
		JMenuItem btMinhasDegustacao = new JMenuItem("Historico");
		mnNewMenu_6.add(btMinhasDegustacao);
		
		JMenuItem btPesquisa = new JMenuItem("Pesquisar");
		mnNewMenu_6.add(btPesquisa);
		
		JMenu mnNewMenu_3 = new JMenu("Estatísticas");
		mnNewMenu_3.setFont(new Font("Arial", Font.PLAIN, 12));
		menuBar.add(mnNewMenu_3);
		
		JMenu mnNewMenu_4 = new JMenu("Galeria de Cervejas");
		menuBar.add(mnNewMenu_4);
		
		JMenu btMeuPerfil = new JMenu("Meu perfil");
		btMeuPerfil.setFont(new Font("Arial", Font.PLAIN, 12));
		menuBar.add(btMeuPerfil);
		
		JMenuItem btPerfilAlterar = new JMenuItem("Alterar");
		btPerfilAlterar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setContentPane(new TelaPerfil(usuario) );
				setVisible(true);
				
			}
		});
		btMeuPerfil.add(btPerfilAlterar);
		
		JMenuItem mntmNewMenuItem = new JMenuItem("Logout");
		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TelaLogin tLogin = new TelaLogin();
				tLogin.setVisible(true);				
			}
		});
		btMeuPerfil.add(mntmNewMenuItem);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new MigLayout("", "[][grow][]", "[][][][grow][]"));
		
		JLabel lblNewLabel = new JLabel("Bem vindo " + usuario.getNome());
		lblNewLabel.setFont(new Font("Arial", Font.PLAIN, 22));
		contentPane.add(lblNewLabel, "cell 1 2,alignx center");
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setIcon(new ImageIcon(TelaPrincipal.class.getResource("/Imagens/iconeprincipal.png")));
		contentPane.add(lblNewLabel_1, "cell 1 3");

	}

}
