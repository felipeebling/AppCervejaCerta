import java.awt.Color;
import javax.swing.JPanel;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.LinkedList;

import net.miginfocom.swing.MigLayout;

public class TelaComparacao extends JPanel {

	private static final long serialVersionUID = 1L;
	private LinkedList<Cerveja> listaceva;
	private JComboBox<String> combo1 = new JComboBox<String>();
	private JComboBox<String> combo2 = new JComboBox<String>();
	private JTable table = new JTable(); 

	public TelaComparacao(Usuario u) {
		setBackground(new Color(255, 248, 231));
		setLayout(new MigLayout("", "[grow][grow]", "[][][grow]"));

		
		CervejaDao cd = new CervejaDao();
		listaceva = cd.listar(u.getId());
		
		
		for (Cerveja c : listaceva) {
			combo1.addItem(c.getNome() + " - " + c.getDataDesgustacao());
			combo2.addItem(c.getNome() + " - " + c.getDataDesgustacao());
		}

		add(combo1, "cell 0 0,growx");
		add(combo2, "cell 1 0,growx");

		JButton btComparar = new JButton("Comparar");
		btComparar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				comparar();
			}
		});
		btComparar.setBackground(new Color(92, 58, 30));
		btComparar.setForeground(new Color(255, 255, 255));
		btComparar.setContentAreaFilled(false);
		btComparar.setOpaque(true);
		add(btComparar,"cell 0 1 2 1,alignx center,w 150!");

		DefaultTableModel modelo = new DefaultTableModel();

		modelo.addColumn("Característica");
		modelo.addColumn("Cerveja 1");
		modelo.addColumn("Cerveja 2");

		table.setModel(modelo);
		add(new JScrollPane(table), "cell 0 2 2 1,grow");
	}

	public void comparar() {
		if (listaceva.size() < 2) {
			JOptionPane.showMessageDialog(null, "Cadastre pelo menos 2 cervejas!");
			return;
		}

		Cerveja c1 = listaceva.get(combo1.getSelectedIndex());
		Cerveja c2 = listaceva.get(combo2.getSelectedIndex());

		DefaultTableModel modelo = (DefaultTableModel) table.getModel();
		modelo.setRowCount(0);

		modelo.addRow(new String[] {"Nome", c1.getNome(), c2.getNome()});
		modelo.addRow(new String[] {"Tipo", c1.getTipo(), c2.getTipo()});
		modelo.addRow(new String[] {"Teor alcoólico", c1.getTeorAlcolico() + "%", c2.getTeorAlcolico() + "%"});
		modelo.addRow(new String[] {"IBU", c1.getIbu() + "", c2.getIbu() + ""});
		modelo.addRow(new String[] {"País", c1.getPaisOrigem(), c2.getPaisOrigem()});
		modelo.addRow(new String[] {"Fabricante", c1.getFabricante(), c2.getFabricante()});
		modelo.addRow(new String[] {"Avaliação", c1.getAvaliacao() + "", c2.getAvaliacao() + ""});
	}
}
