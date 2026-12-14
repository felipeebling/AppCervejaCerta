import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import net.miginfocom.swing.MigLayout;

public class TelaPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private static Usuario usuario;
	private String[] frases = {
		    "A vida é curta demais para cerveja ruim.",
		    "Não é um bar, é um laboratório de degustação.",
		    "O importante é ter equilíbrio. Entre o malte e o lúpulo.",
		    "Cerveja gelada, coração aquecido.",
		    "Degustar também é produzir conhecimento.",
		    "Minha especialidade é análise de líquidos.",
		    "Nem toda loira é Pilsen.",
		    "Cerveja sem avaliação é pesquisa incompleta.",
		    "O lúpulo nunca me decepcionou.",
		    "Isso não é um aplicativo, é um currículo cervejeiro.",
		    "Aqui a única coisa amarga é o IBU.",
		    "Cada cerveja tem uma história. Registre a sua.",
		    "Não julgue uma cerveja pelo rótulo.",
		    "Malte, lúpulo e decisões questionáveis.",
		    "Em busca da cerveja nota 10.",
		    "Mais perdido que uma IPA em uma festa de Pilsen.",
		    "O conhecimento está no fundo do copo.",
		    "Seu histórico de degustação é patrimônio cultural.",
		    "Sistema oficialmente movido a malte.",
		    "Nem só de código vive o programador.",
		    "Erro 404: cerveja não encontrada.",
		    "Banco de dados cheio, copo vazio.",
		    "Java para programar, cerveja para degustar.",
		    "Fermentando novas ideias desde sempre.",
		    "A espuma passa, a avaliação fica."
		};

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TelaPrincipal frame = new TelaPrincipal(usuario);
					frame.setVisible(true);
					frame.setLocationRelativeTo(null);
					frame.setSize(800, 800);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public TelaPrincipal(Usuario u) {
		usuario = u;

		setTitle("Cerveja Certa");
		setIconImage(new ImageIcon(TelaPrincipal.class.getResource("/Imagens/icone_cerveja_certa.png")).getImage());
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(200, 200, 800, 800);

		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);

		JMenu mnNewMenu_2 = new JMenu("CervejaCerta");
		mnNewMenu_2.setIcon(new ImageIcon(TelaPrincipal.class.getResource("/Imagens/icone_cerveja_certa.png")));
		menuBar.add(mnNewMenu_2);

		JMenuItem mntmNewMenuItem_1 = new JMenuItem("Tela Principal");
		mntmNewMenuItem_1.setIcon(new ImageIcon(TelaPrincipal.class.getResource("/Imagens/icone_tela_principal.png")));
		mntmNewMenuItem_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TelaPrincipal tela = new TelaPrincipal(u);
				tela.setLocationRelativeTo(null);
				tela.setVisible(true);
				dispose();
			}
		});
		mnNewMenu_2.add(mntmNewMenuItem_1);
		
		JMenu mnNewMenu_1 = new JMenu("Degustação");
		mnNewMenu_1.setFont(new Font("Arial", Font.PLAIN, 12));
		menuBar.add(mnNewMenu_1);
		mnNewMenu_1.setIcon(new ImageIcon(TelaPrincipal.class.getResource("/Imagens/icone_degustacao.png")));
		
		JMenuItem btComparar = new JMenuItem("Comparar ");
		btComparar.setFont(new Font("Segoe UI", Font.PLAIN, 12));
		mnNewMenu_1.add(btComparar);
		btComparar.setIcon(new ImageIcon(TelaPrincipal.class.getResource("/Imagens/icone_comparar.png")));
		btComparar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setContentPane(new TelaComparacao(usuario));
				setVisible(true);
			}
		});
		
		JMenuItem BtRegistro = new JMenuItem("Registrar");
		BtRegistro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setContentPane( new CadastrarCervejaDegustada(usuario));
		        setVisible(true);
			}
		});
		 
		
		
		BtRegistro.setFont(new Font("Segoe UI", Font.PLAIN, 12));
		mnNewMenu_1.add(BtRegistro);
		BtRegistro.setIcon(new ImageIcon(TelaPrincipal.class.getResource("/Imagens/icone_registrar.png")));
		
		JMenu mnNewMenu_6 = new JMenu("Minhas Degustacoes");
		mnNewMenu_6.setFont(new Font("Arial", Font.PLAIN, 12));
		menuBar.add(mnNewMenu_6);
		mnNewMenu_6.setIcon(new ImageIcon(TelaPrincipal.class.getResource("/Imagens/icone_lista.png")));
		
		JMenuItem btMinhasDegustacao = new JMenuItem("Gerenciamento");
		btMinhasDegustacao.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setContentPane(new TelaListaCervejas(u));
				setVisible(true);
				
			}
		});
		mnNewMenu_6.add(btMinhasDegustacao);
		btMinhasDegustacao.setIcon(new ImageIcon(TelaPrincipal.class.getResource("/Imagens/icone_historico.png")));
		
		JMenu mnNewMenu_3 = new JMenu("Estatísticas");
		mnNewMenu_3.setFont(new Font("Arial", Font.PLAIN, 12));
		menuBar.add(mnNewMenu_3);
		mnNewMenu_3.setIcon(new ImageIcon(TelaPrincipal.class.getResource("/Imagens/icone_estatisticas.png")));
		
		JMenuItem botaoTelaEstatistica = new JMenuItem("Ver estatisticas");
		botaoTelaEstatistica.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setContentPane(new TelaEstatistica(u));
				setVisible(true);
			}
		});
		botaoTelaEstatistica.setIcon(new ImageIcon(TelaPrincipal.class.getResource("/Imagens/icone_ver_estatisticas.png")));
		mnNewMenu_3.add(botaoTelaEstatistica);

		JMenu mnNewMenu_4 = new JMenu("Galeria de Cervejas");
		menuBar.add(mnNewMenu_4);
		mnNewMenu_4.setIcon(new ImageIcon(TelaPrincipal.class.getResource("/Imagens/icone_galeria.png")));

		JMenuItem botaoGaleria = new JMenuItem("Ver Galeria");
		botaoGaleria.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				setContentPane(new TelaGaleria());
				setVisible(true);
			}
		});
		botaoGaleria.setIcon(new ImageIcon(TelaPrincipal.class.getResource("/Imagens/icone_ver_galeria.png")));
		mnNewMenu_4.add(botaoGaleria);
		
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
		btPerfilAlterar.setIcon(new ImageIcon(TelaPrincipal.class.getResource("/Imagens/icone_alterar.png")));
		btMeuPerfil.setIcon(new ImageIcon(TelaPrincipal.class.getResource("/Imagens/icone_perfil.png")));
		
		JMenuItem mntmNewMenuItem = new JMenuItem("Logout");
		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				TelaLogin tLogin = new TelaLogin();
				tLogin.setLocationRelativeTo(null);
				tLogin.setVisible(true);
				dispose();
			}
		});
		btMeuPerfil.add(mntmNewMenuItem);
		mntmNewMenuItem.setIcon(new ImageIcon(TelaPrincipal.class.getResource("/Imagens/icone_logout.png")));
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setBackground(new Color(255, 248, 231));
		contentPane.setLayout(new MigLayout("", "[grow][grow][grow]", "[][][][][grow][]"));
		
		JLabel lblNewLabel = new JLabel("Bem vindo " + usuario.getNome());
		lblNewLabel.setFont(new Font("Arial", Font.PLAIN, 22));
		contentPane.add(lblNewLabel, "cell 1 2,alignx center");
		
		JLabel lbFrase = new JLabel("");
		lbFrase.setFont(new Font("Arial", Font.PLAIN, 22));
		contentPane.add(lbFrase, "cell 1 3,alignx center");
		
		int n = (int)  (Math.random() * frases.length);
		lbFrase.setText(frases[n]);		
		
		
		JLabel imagem = new JLabel("");
		imagem.setIcon(new ImageIcon(TelaPrincipal.class.getResource("/Imagens/telaprincipal.png")));
		contentPane.add(imagem, "cell 1 4,alignx center");

	}

}
