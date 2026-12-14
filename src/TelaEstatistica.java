import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JLabel;
import net.miginfocom.swing.MigLayout;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.Button;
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

	/**
	 * Create the panel.
	 */
	public TelaEstatistica(Usuario u) {
		usuario = u;
		setLayout(new MigLayout("", "[][grow][]", "[][][grow][][][][][][][][][][]"));
		
		JLabel lblNewLabel = new JLabel("Ano:");
		add(lblNewLabel, "cell 0 0,alignx trailing");
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"2026", "2027"}));
		add(comboBox, "cell 1 0,growx");
		
		JLabel lblNewLabel_1 = new JLabel("Media por tipode cerveja:");
		add(lblNewLabel_1, "cell 1 1");
		
		tabelamedia = new JTable();
		tabelamedia.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Tipo", "Media"
			}
		));
		
		
		JScrollPane scrollPane1 = new JScrollPane(tabelamedia);
		add(scrollPane1, "cell 1 2 1 4,growx,height 200");
		
		Button button = new Button("Buscar Dados");
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				CervejaDao ceva = new CervejaDao();

				int ano = Integer.parseInt(comboBox.getSelectedItem().toString());

			
				LinkedList<String[]> listaMedia = ceva.mediaPorTipo(usuario.getId());

				DefaultTableModel modeloMedia = (DefaultTableModel) tabelamedia.getModel();

				modeloMedia.setRowCount(0);

				for (String[] linha : listaMedia) {
					System.out.print(linha);
				    modeloMedia.addRow(linha);
				}

				
				LinkedList<String[]> listaRanking = ceva.rankingFavoritas(usuario.getId());

				DefaultTableModel modeloRanking = (DefaultTableModel) tabelaranking.getModel();

				modeloRanking.setRowCount(0);

				for (String[] linha : listaRanking) {
					System.out.print(linha);
				    modeloRanking.addRow(linha);
				}

				
				LinkedList<String[]> listaMes = ceva.degustacoesPorMes(usuario.getId(), ano);

				DefaultTableModel modeloMes = (DefaultTableModel) tabelatotames.getModel();

				modeloMes.setRowCount(0);

				for (String[] linha : listaMes) {
					System.out.print(linha);
				    modeloMes.addRow(linha);
				}
			}
		});
		
		JLabel lblNewLabel_2 = new JLabel("Ranking das cervejas");
		add(lblNewLabel_2, "cell 1 6");
		
		
		tabelaranking = new JTable();
		tabelaranking.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {	
				"Posição", "Nome","Tipo","Nota"
			}
		));
		JScrollPane scrollPane2 = new JScrollPane(tabelaranking);
		add(scrollPane2, "cell 1 7,growx,height 200");
		
		tabelatotames = new JTable();
		tabelatotames.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {	
				"Mês", " Quantidade"
			}
		));
		JScrollPane scrollPane3 = new JScrollPane(tabelatotames);
		add(scrollPane3, "cell 1 9,growx,height 200");
		add(button, "cell 1 12,growx");

	}

}
