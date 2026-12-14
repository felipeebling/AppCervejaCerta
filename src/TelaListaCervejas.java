import java.awt.Color;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import net.miginfocom.swing.MigLayout;


import javax.swing.JTable;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.LinkedList;
import java.awt.event.ActionEvent;
import javax.swing.SwingUtilities;

public class TelaListaCervejas extends JPanel {

	private static final long serialVersionUID = 1L;
	private Usuario usuario;
	private JTextField nomeCeva;
	private JTextField data;
	private LinkedList<Cerveja> listaceva;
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
	private JTextField paisOrigem;
	private JTextField notaMinima;
	private JTable table;
	private JComboBox comboBox = new JComboBox(tiposCerveja);

	/**
	 * Create the panel.
	 */
	
	
	
	public TelaListaCervejas( Usuario u) {
		usuario = u;
		System.out.print(u.toString());
		
		setBackground(new Color(255, 248, 231));
		setLayout(new MigLayout("", "[][364.00,grow][grow]", "[][][][][][][grow][grow][]"));
		
		JLabel lbNome = new JLabel("Nome");
		add(lbNome, "cell 0 0,alignx center");
		
		nomeCeva = new JTextField();
		add(nomeCeva, "cell 1 0 2 1,growx");
		nomeCeva.setColumns(10);
		
		JLabel lbData = new JLabel("Data");
		add(lbData, "cell 0 1,alignx center");
		
		data = new JTextField();
		data.setColumns(10);
		add(data, "cell 1 1 2 1,growx");
		
		JLabel lbEstilo = new JLabel("Tipo");
		add(lbEstilo, "cell 0 2,alignx center");
		
		
		add(comboBox, "cell 1 2 2 1,growx");
		
		JLabel lblPais = new JLabel("Pais");
		add(lblPais, "cell 0 3,alignx center");
		
		paisOrigem = new JTextField();
		paisOrigem.setColumns(10);
		add(paisOrigem, "cell 1 3 2 1,growx");
		
		JLabel lblNota = new JLabel("Nota minima");
		add(lblNota, "cell 0 4,alignx center");
		
		notaMinima = new JTextField();
		notaMinima.setColumns(10);
		add(notaMinima, "cell 1 4 2 1,growx");
		
		JButton btPesquisar = new JButton("Pesquisar");
		btPesquisar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				pesquisar();
					
					
				}
				
			
		});
		btPesquisar.setBackground(new Color(92, 58, 30));
		btPesquisar.setForeground(new Color(255, 255, 255));
		btPesquisar.setContentAreaFilled(false);
		btPesquisar.setOpaque(true);
		add(btPesquisar,"cell 0 5 3 1,width 150!,alignx center");
		table = new JTable();

		DefaultTableModel modelo = new DefaultTableModel();

		modelo.addColumn("ID");
		modelo.addColumn("Nome");
		modelo.addColumn("Tipo");
		modelo.addColumn("Nota");
		modelo.addColumn("Data");

		table.setModel(modelo);

		JScrollPane scrollPane = new JScrollPane(table);
		add(scrollPane, "cell 0 6 3 1,grow");
		
		JButton btExcluir = new JButton("Excluir");
		btExcluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				deletar();
			
			}
		});
		btExcluir.setBackground(new Color(92, 58, 30));
		btExcluir.setForeground(new Color(255, 255, 255));
		btExcluir.setContentAreaFilled(false);
		btExcluir.setOpaque(true);
		add(btExcluir,"flowx,cell 0 7 3 1,alignx center,w 150!");
		
		JButton btVer = new JButton("Ver");
		btVer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				alterar();
				
				
			}
		});
		btVer.setBackground(new Color(92, 58, 30));
		btVer.setForeground(new Color(255, 255, 255));
		btVer.setContentAreaFilled(false);
		btVer.setOpaque(true);
		add(btVer,"cell 0 7 3 1,w 150!");
		
		table.getColumnModel().getColumn(0).setMaxWidth(40);  
		table.getColumnModel().getColumn(1).setPreferredWidth(180); 
		table.getColumnModel().getColumn(2).setPreferredWidth(230); 
		table.getColumnModel().getColumn(3).setMaxWidth(60);  
		table.getColumnModel().getColumn(4).setPreferredWidth(100);
		pesquisar();
		
		
		
		
		
		

	}
	
	

	public void alterar() {
		int linha = table.getSelectedRow();

		if (linha == -1) {
			JOptionPane.showMessageDialog(null, "Selecione uma cerveja");
			return;
		}

		Cerveja cerveja = listaceva.get(linha);
		
        //troca para outro jpanel
		JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
		frame.setContentPane(new AlterarCervejaDegustada(cerveja));
		frame.revalidate();
		frame.repaint();
		 
		 
		
		 
	}
	
	public void pesquisar() {
		String tipo = comboBox.getSelectedItem().toString().trim();
		
		CervejaDao  cd = new CervejaDao();
		Double nota = null;

		if (!notaMinima.getText().trim().isEmpty()) {

		    nota = Double.parseDouble(notaMinima.getText().trim());

		    if (nota < 0 || nota > 10) 
		        JOptionPane.showMessageDialog(null, "Nota deve ser entre 0 e 10");
		}
		if(tipo.equals("Todos")) 
			tipo = null;
		
		listaceva = cd.pesquisar(usuario.getId(),nomeCeva.getText().trim(), 
				tipo ,data.getText().trim(),
				paisOrigem.getText().trim(), nota);
		
		DefaultTableModel modelo = (DefaultTableModel) table.getModel();
		modelo.setRowCount(0);
		
		for (Cerveja cerveja : listaceva) {
			
			modelo.addRow(new String[] {
					 cerveja.getId()+"",
				     cerveja.getNome(),
				     cerveja.getTipo(),
				     cerveja.getAvaliacao()+"",
				    cerveja.getDataDesgustacao()
				});
		}
		
		
		
	}
	
	public void deletar() {
		//DefaultTableModel modelo = (DefaultTableModel) table.getModel();
		int linha = table.getSelectedRow();

		if (linha == -1) {
		    JOptionPane.showMessageDialog(null, "Selecione uma cerveja!");
		    return;
		}

		int id = Integer.parseInt(table.getValueAt(linha, 0).toString());

		int opcao = JOptionPane.showConfirmDialog(null,
		        "Deseja excluir esta cerveja?",
		        "Confirmar exclusão",
		        JOptionPane.YES_NO_OPTION);

		if (opcao == JOptionPane.YES_OPTION) {

		    CervejaDao cd = new CervejaDao();

		    if (cd.excluir(id, usuario.getId())) {
		        JOptionPane.showMessageDialog(null, "Cerveja excluída!");
		        pesquisar();
		    } else {
		        JOptionPane.showMessageDialog(null, "Erro ao excluir!");
		    }
		}
		
	}
	
	
}
