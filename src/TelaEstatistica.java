import java.awt.Color;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JLabel;
import net.miginfocom.swing.MigLayout;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionListener;
import java.util.LinkedList;
import java.awt.event.ActionEvent;

public class TelaEstatistica extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTable tabelamedia;
	private JTable tabelaranking;
	private JTable tabelatotames;
	private Usuario usuario;
	private String[] meses = {
			"0", "Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho",
			"Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"
		};

	/**
	 * Create the panel.
	 */
	public TelaEstatistica(Usuario u) {
		usuario = u;
		setBackground(new Color(255, 248, 231));
		setLayout(new MigLayout("", "[][grow][]", "[][][grow][][][][][][][][][][]"));
		
		JLabel lblNewLabel = new JLabel("Ano:");
		add(lblNewLabel, "cell 0 0,alignx trailing");
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"2026", "2027"}));
		add(comboBox, "cell 1 0,growx");
		
		JLabel lblNewLabel_1 = new JLabel("Media por tipode cerveja:");
		add(lblNewLabel_1, "cell 1 1");
		
		tabelamedia = new JTable();
		DefaultTableModel modelo1 = new DefaultTableModel();

		modelo1.addColumn("Tipo");
		modelo1.addColumn("Media");

		tabelamedia.setModel(modelo1);
		
		
		JScrollPane scrollPane1 = new JScrollPane(tabelamedia);
		add(scrollPane1, "cell 1 2 1 4,growx,height 200");
		
		JButton button = new JButton("Buscar Dados");
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				CervejaDao ceva = new CervejaDao();

				int ano = Integer.parseInt(comboBox.getSelectedItem().toString());

			
				LinkedList<String[]> listaMedia = ceva.mediaPorTipo(usuario.getId());

				DefaultTableModel modeloMedia = (DefaultTableModel) tabelamedia.getModel();

				modeloMedia.setRowCount(0);

				for (String[] linha : listaMedia) {
					
				    modeloMedia.addRow(linha);
				}

				
				LinkedList<String[]> listaRanking = ceva.rankingFavoritas(usuario.getId());

				DefaultTableModel modeloRanking = (DefaultTableModel) tabelaranking.getModel();

				modeloRanking.setRowCount(0);

				for (String[] linha : listaRanking) {
					
				    modeloRanking.addRow(linha);
				}

				
				LinkedList<String[]> listaMes = ceva.degustacoesPorMes(usuario.getId(), ano);

				DefaultTableModel modeloMes = (DefaultTableModel) tabelatotames.getModel();

				modeloMes.setRowCount(0);

				for (String[] linha : listaMes) {
					linha[0] = meses[Integer.parseInt(linha[0])];
					
				    modeloMes.addRow(linha);
				}
			}
		});
		
		JLabel lblNewLabel_2 = new JLabel("Ranking das cervejas");
		add(lblNewLabel_2, "cell 1 6");
		
		
		tabelaranking = new JTable();
		DefaultTableModel modelo2 = new DefaultTableModel();

		modelo2.addColumn("Posição");
		modelo2.addColumn("Nome");
		modelo2.addColumn("Tipo");
		modelo2.addColumn("Nota");

		tabelaranking.setModel(modelo2);
		JScrollPane scrollPane2 = new JScrollPane(tabelaranking);
		scrollPane2.setBackground(Color.WHITE);
		add(scrollPane2, "cell 1 7,growx,height 200");
		
		tabelatotames = new JTable();
		DefaultTableModel modelo3 = new DefaultTableModel();

		modelo3.addColumn("Mês");
		modelo3.addColumn("Quantidade");

		tabelatotames.setModel(modelo3);
		JScrollPane scrollPane3 = new JScrollPane(tabelatotames);
		scrollPane3.setBackground(Color.WHITE);
		add(scrollPane3, "cell 1 9,growx,height 200");
		button.setBackground(new Color(92, 58, 30));
		button.setForeground(new Color(255, 255, 255));
		button.setContentAreaFilled(false);
		button.setOpaque(true);
		add(button, "cell 1 12,alignx center,w 150!");

	}

}
