import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AplikasiBiodata extends JFrame {
    
    private JTextField txtNim, txtNama, txtProdi;
    private JTextArea txtOutput;
    private JButton btnTampilkan, btnReset;

    public AplikasiBiodata() {
        super("Aplikasi Biodata Mahasiswa");

        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
        setLayout(new BorderLayout(10, 10));

       
        JPanel panelInput = new JPanel(new GridLayout(3, 2, 5, 10));
        panelInput.setBorder(BorderFactory.createTitledBorder("Input Data"));

        panelInput.add(new JLabel("NIM"));
        txtNim = new JTextField();
        panelInput.add(txtNim);

        panelInput.add(new JLabel("Nama"));
        txtNama = new JTextField();
        panelInput.add(txtNama);

        panelInput.add(new JLabel("Program Studi"));
        txtProdi = new JTextField();
        panelInput.add(txtProdi);

        JPanel panelButton = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnTampilkan = new JButton("Tampilkan");
        btnReset = new JButton("Reset");
        panelButton.add(btnTampilkan);
        panelButton.add(btnReset);

        JPanel panelTop = new JPanel(new BorderLayout());
        panelTop.add(panelInput, BorderLayout.NORTH);
        panelTop.add(panelButton, BorderLayout.CENTER);

        JPanel panelOutput = new JPanel(new BorderLayout());
        panelOutput.setBorder(BorderFactory.createTitledBorder("Output"));
        txtOutput = new JTextArea();
        txtOutput.setEditable(false); 
        txtOutput.setFont(new Font("Monospaced", Font.PLAIN, 14)); 
        
        JScrollPane scrollPane = new JScrollPane(txtOutput);
        panelOutput.add(scrollPane, BorderLayout.CENTER);

        add(panelTop, BorderLayout.NORTH);
        add(panelOutput, BorderLayout.CENTER);

        btnTampilkan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nim = txtNim.getText();
                String nama = txtNama.getText();
                String prodi = txtProdi.getText();

                String hasil = "========== BIODATA MAHASISWA ==========\n\n" +
                               "NIM           : " + nim + "\n" +
                               "Nama          : " + nama + "\n" +
                               "Program Studi : " + prodi + "\n";
                               
                txtOutput.setText(hasil);
            }
        });

        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtNim.setText("");
                txtNama.setText("");
                txtProdi.setText("");
                txtOutput.setText("");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new AplikasiBiodata().setVisible(true);
            }
        });
    }
}