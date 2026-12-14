import java.awt.Color;
import javax.swing.JPanel;
import net.miginfocom.swing.MigLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class AlterarCervejaDegustada extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField nome;
	private JTextField teor;
	private JTextField ibu;
	private JTextField paisOrigem;
	private JTextField data;
	private JTextField local;
	private JTextField nota;
	private JTextField comentario;
	private JTextField fabricante;
	private Cerveja cerveja;
	private String[] tiposCerveja = {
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

	/**
	 * Create the panel.
	 */
	public AlterarCervejaDegustada(Cerveja c) {
		cerveja = c;
		setBackground(new Color(255, 248, 231));
		setLayout(new MigLayout("", "[107.00][grow]", "[][][][][][][][][][][]"));
		
		JLabel lblNome = new JLabel("Nome");
		add(lblNome, "cell 0 0,alignx center");
		
		nome = new JTextField();
		add(nome, "cell 1 0,growx");
		nome.setColumns(10);
		
		JLabel lblEstilo = new JLabel("Tipo");
		add(lblEstilo, "cell 0 1,alignx center");
		
		JComboBox comboBox = new JComboBox(tiposCerveja);
		add(comboBox, "cell 1 1,growx");
		
		
		JLabel lblTeor = new JLabel("Teor");
		add(lblTeor, "cell 0 2,alignx center");
		
		teor = new JTextField();
		teor.setColumns(10);
		add(teor, "cell 1 2,growx");
		
		JLabel lblIbu = new JLabel("IBU");
		add(lblIbu, "cell 0 3,alignx center");
		
		ibu = new JTextField();
		ibu.setColumns(10);
		add(ibu, "cell 1 3,growx");
		
		JLabel lblPaisOrigem = new JLabel("Pais origem");
		add(lblPaisOrigem, "cell 0 4,alignx center");
		
		paisOrigem = new JTextField();
		paisOrigem.setColumns(10);
		add(paisOrigem, "cell 1 4,growx");
		
		JLabel lblFabricante = new JLabel("Data ");
		add(lblFabricante, "cell 0 5,alignx center");
		
		data = new JTextField();
		data.setColumns(10);
		add(data, "cell 1 5,growx");
		
		JLabel lblLocal = new JLabel("Local");
		add(lblLocal, "cell 0 6,alignx center");
		
		local = new JTextField();
		local.setColumns(10);
		add(local, "cell 1 6,growx");
		
		JLabel bota = new JLabel("Nota (0 a 10)");
		add(bota, "cell 0 7,alignx center");
		
		nota = new JTextField();
		nota.setColumns(10);
		
		add(nota, "cell 1 7,growx");
		
		JLabel lblComentario = new JLabel("Comentario");
		add(lblComentario, "cell 0 8,alignx center");
		
		comentario = new JTextField();
		comentario.setColumns(10);
		add(comentario, "cell 1 8,growx");
		
		JLabel lblFabricanteCampo = new JLabel("Fabricante");
		add(lblFabricanteCampo, "cell 0 9,alignx center");
		
		fabricante = new JTextField();
		fabricante.setColumns(10);
		add(fabricante, "cell 1 9,growx");
		
		JButton btnNewButton = new JButton("Alterar");
		
		fabricante.setText(cerveja.getFabricante());
		nota.setText(cerveja.getAvaliacao()+"");
		comentario.setText(cerveja.getComentarios());
		local.setText(cerveja.getLocalDesgustacao());
		data.setText(cerveja.getDataDesgustacao());
		paisOrigem.setText(cerveja.getPaisOrigem());
		ibu.setText(cerveja.getIbu()+"");
		teor.setText(cerveja.getTeorAlcolico()+"");
		nome.setText(cerveja.getNome());
		
		int num = 0;

		for (String tipo : tiposCerveja) {

		    if (tipo.equals(cerveja.getTipo())) {
		        comboBox.setSelectedIndex(num);
		        break;
		    }

		    num++;
		}
		
		
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
				
			if( nome.getText().isEmpty() || teor.getText().isEmpty() || ibu.getText().isEmpty() ||
					paisOrigem.getText().isEmpty() || fabricante.getText().isEmpty() || data.getText().isEmpty() || local.getText().isEmpty() ||
					nota.getText().isEmpty()  || comentario.getText().isEmpty() ) {
				JOptionPane.showMessageDialog(null, "Revise os dados faltando!!!!!!");
				
			}else {
				Double notaA = Double.parseDouble(nota.getText());
				
				if(notaA < 0 || notaA > 10  ) {
				JOptionPane.showMessageDialog(null, "Nota precisa ser entre 0 e 10!");}
				else {
					
					CervejaDao cv = new CervejaDao();
				Cerveja  ceva = new Cerveja(
							 nome.getText().trim(),
							 comboBox.getSelectedItem().toString(),
							 Double.parseDouble(teor.getText()), 
							 Integer.parseInt(ibu.getText()),
							 paisOrigem.getText().trim(),
							 fabricante.getText().trim(),
							 data.getText().trim(),
							 local.getText().trim(),
							 Double.parseDouble(nota.getText()),
							 comentario.getText().trim()
							);
				
				 ceva.setIdUsuario(cerveja.getIdUsuario());
				 ceva.setId(cerveja.getId());
		
				
					if (cv.alteraCerveja(ceva)) {
						JOptionPane.showMessageDialog(null, "A ceva foi alterada!!!");
						nome.setText("");
						teor.setText("");
						ibu.setText("");
						paisOrigem.setText("");
						data.setText("");
						local.setText("");
						nota.setText("");
						comentario.setText("");
						fabricante.setText("");
						}else 
							JOptionPane.showMessageDialog(null, "erro ao alterar cerveja");

						   
					
					 
				}
				
			}
			
			
				
				
				
			}
		});
		btnNewButton.setBackground(new Color(92, 58, 30));
		btnNewButton.setForeground(new Color(255, 255, 255));
		btnNewButton.setContentAreaFilled(false);
		btnNewButton.setOpaque(true);
		add(btnNewButton, "cell 1 10,alignx center,w 150!");

	}

}
