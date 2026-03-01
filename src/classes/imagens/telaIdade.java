package classes.imagens;

import javax.swing.*;
import java.awt.*;
import java.time.Year;

public class telaIdade extends JFrame {

    private JPanel painel;
    private JLabel lblAnoAtualValor;
    private JSpinner spnAnoNascimento;
    private JLabel lblResultadoValor;


    public telaIdade() {
        configurarJanela();
        criarPainelPrincipal();
        criarComponentes();
        setVisible(true);
    }

    private void configurarJanela() {
        setTitle("Calculadora de Idade");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void criarPainelPrincipal() {
        painel = new JPanel();
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));
        painel.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        add(painel);
    }

    private void criarComponentes() {

        int anoAtual = Year.now().getValue(); //pega o ano atual do relógio do sistema e guarda num inteiro

        JPanel linhaAnoAtual = new JPanel(new FlowLayout((FlowLayout.LEFT))); //cria uma linha e define que os componentes dentro dele vão ficar organizado, alinhados à esquerda.
        JLabel lblAnoAtual = new JLabel("Ano Atual:");
        lblAnoAtualValor = new JLabel(String.valueOf(anoAtual));
        linhaAnoAtual.add(lblAnoAtual);
        linhaAnoAtual.add(lblAnoAtualValor);


        JPanel linhaNascimento = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel lblNascimento = new JLabel("Ano de Nascimento:");

        SpinnerNumberModel modelo = new SpinnerNumberModel(
                // 4 paramêtros do SpinnerNumberModel
                anoAtual,
                1900,
                anoAtual,
                1
        );

        spnAnoNascimento = new JSpinner(modelo);

        linhaNascimento.add(lblNascimento);
        linhaNascimento.add(spnAnoNascimento);

        JButton btnCalcular = new JButton("calcular idade");
        btnCalcular.addActionListener(e -> calcularIdade());

        JPanel linhaResultado = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel lblResultadoTexto = new JLabel("No final desse ano, sua idade será:");
        lblResultadoValor = new JLabel("0");
        lblResultadoValor.setFont(new Font( "Arial", Font.BOLD, 24));

        linhaResultado.add(lblResultadoTexto);
        linhaResultado.add(lblResultadoValor);

        painel.add(linhaAnoAtual);
        painel.add(linhaNascimento);
        painel.add(Box.createVerticalStrut(10));
        painel.add(btnCalcular);
        painel.add(Box.createVerticalStrut(15));
        painel.add(linhaResultado);

        pack(); // manda o JFrame recalcular o tamanho ideal baseado no tamanho preferido dos componentes
    }

    private void calcularIdade() {
        int anoAtual = Year.now().getValue();
        int anoNascimento = (int) spnAnoNascimento.getValue();
        int idade = anoAtual - anoNascimento;
        lblResultadoValor.setText(String.valueOf(idade));
    }


public static void main(String[] args) {SwingUtilities.invokeLater(telaIdade::new);

    }
}




