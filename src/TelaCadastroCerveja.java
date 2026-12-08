import javax.swing.*;
import java.awt.*;
import java.io.File;

public class TelaCadastroCerveja extends JFrame {

    private JTextField txtNome, txtTeor, txtIbu, txtPais, txtFabricante, txtData, txtLocal;
    private JComboBox<String> cbEstilo;
    private JSpinner spNota;
    private JTextArea txtComentarios;
    private String caminhoFoto = "";

    public TelaCadastroCerveja() {
        setTitle("Cadastrar Cerveja");
        setSize(500, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new BorderLayout(10, 10));

        JPanel painelCampos = new JPanel(new GridLayout(11, 2, 5, 5));
        painelCampos.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        painelCampos.add(new JLabel("Nome:"));
        txtNome = new JTextField();
        painelCampos.add(txtNome);

        painelCampos.add(new JLabel("Estilo:"));
        cbEstilo = new JComboBox<>(new String[]{"Pilsen", "IPA", "Stout", "Weiss", "Lager"});
        painelCampos.add(cbEstilo);

        painelCampos.add(new JLabel("Teor Alcoólico (%):"));
        txtTeor = new JTextField();
        painelCampos.add(txtTeor);

        painelCampos.add(new JLabel("IBU:"));
        txtIbu = new JTextField();
        painelCampos.add(txtIbu);

        painelCampos.add(new JLabel("País:"));
        txtPais = new JTextField();
        painelCampos.add(txtPais);

        painelCampos.add(new JLabel("Fabricante:"));
        txtFabricante = new JTextField();
        painelCampos.add(txtFabricante);

        painelCampos.add(new JLabel("Data:"));
        txtData = new JTextField();
        painelCampos.add(txtData);

        painelCampos.add(new JLabel("Local:"));
        txtLocal = new JTextField();
        painelCampos.add(txtLocal);

        painelCampos.add(new JLabel("Nota (0 a 10):"));
        spNota = new JSpinner(new SpinnerNumberModel(5, 0, 10, 1));
        painelCampos.add(spNota);

        painelCampos.add(new JLabel("Comentários:"));
        txtComentarios = new JTextArea();
        painelCampos.add(new JScrollPane(txtComentarios));

        JPanel painelBotoes = new JPanel();

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Cerveja salva!");
            dispose();
        });

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> dispose());

        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnCancelar);

        getContentPane().add(painelCampos, BorderLayout.CENTER);
        getContentPane().add(painelBotoes, BorderLayout.SOUTH);
    }
}