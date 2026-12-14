import java.awt.Color;
import javax.swing.JPanel;
import net.miginfocom.swing.MigLayout;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionListener;
import java.util.LinkedList;
import java.awt.event.ActionEvent;

public class TelaGaleria extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField nome;
	private String[] tiposCerveja = {
			 "Todos",
		    "American Ale",
		    "American Pale Ale (APA)",
		    "Belgian Ale",
		    "Belgian Blond Ale",
		    "Belgian Dubbel",
		    "Belgian Golden Strong Ale",
		    "Belgian Tripel",
		    "Dark Lager",
		    "English Pale Ale",
		    "European Amber Lager",
		    "Fruit Beer",
		    "India Pale Ale - IPA",
		    "Light Lager Pilsner",
		    "New England Double IPA (NEIPA)",
		    "New England IPA (NEIPA)",
		    "Pilsner",
		    "Porter",
		    "Scottish and Irish Ale",
		    "Sem Glúten - Gluten Free",
		    "Sour Ale",
		    "Specialty",
		    "Stout",
		    "Strong Ale",
		    "Weiss - Weizen",
		    "Witbier"
		};
	private JTable tabelaGaleria;
	/**
	 * Create the panel.
	 */
	public TelaGaleria() {
		setBackground(new Color(255, 248, 231));
		setLayout(new MigLayout("", "[][grow][]", "[][][][][grow]"));
		
		JLabel lblNewLabel = new JLabel("Galeria de Cervejas");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 15));
		add(lblNewLabel, "cell 1 0,alignx center");
		
		JLabel lbnome = new JLabel("Nome: ");
		add(lbnome, "cell 0 1,alignx trailing");
		
		nome = new JTextField();
		add(nome, "cell 1 1,growx");
		nome.setColumns(10);
		
		JLabel tipoa = new JLabel("Tipo: ");
		add(tipoa, "cell 0 2,alignx trailing");
		
		JComboBox tipo = new JComboBox(tiposCerveja);
		add(tipo, "cell 1 2,growx");
		
		JButton btBusca = new JButton("Aplicar");
		btBusca.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
				 CervejaDao ceva = new CervejaDao();

				    LinkedList<Cerveja> lista = ceva.listarGaleria(
				        nome.getText().trim(),
				        tipo.getSelectedItem().toString()
				    );

				    DefaultTableModel modelo = (DefaultTableModel) tabelaGaleria.getModel();

				    modelo.setRowCount(0);

				    for (Cerveja c : lista) {

				        modelo.addRow(new Object[] {
				            c.getNome(),
				            c.getTipo(),
				            c.getTeorAlcolico(),
				            c.getIbu(),
				            c.getPaisOrigem(),
				            c.getFabricante(),
				            c.getAvaliacao(),
				            c.getQuantidadeAvaliacoes()
				        });
				    }
			}
		});
		
		
		
		btBusca.setBackground(new Color(92, 58, 30));
		btBusca.setForeground(new Color(255, 255, 255));
		btBusca.setContentAreaFilled(false);
		btBusca.setOpaque(true);
		add(btBusca,"cell 1 3,alignx center,w 150!");
		
		JScrollPane scrollPane = new JScrollPane();
		add(scrollPane, "cell 1 4,grow");
		
		tabelaGaleria = new JTable();
		DefaultTableModel modeloGaleria = new DefaultTableModel();

		modeloGaleria.addColumn("Nome");
		modeloGaleria.addColumn("Tipo");
		modeloGaleria.addColumn("Álcool (%)");
		modeloGaleria.addColumn("IBU");
		modeloGaleria.addColumn("País");
		modeloGaleria.addColumn("Fabricante");
		modeloGaleria.addColumn("Média");
		modeloGaleria.addColumn("Avaliações");

		tabelaGaleria.setModel(modeloGaleria);
		scrollPane.setViewportView(tabelaGaleria);

	}
	
	

}
