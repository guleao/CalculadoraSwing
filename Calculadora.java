import javax.swing.*;
import java.awt.*;

public class Calculadora extends JFrame {
    private JTextField campo1, campo2;
    private JLabel resultado;

    public Calculadora() {
        setTitle("Calculadora Simples");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel painelEntrada = new JPanel(new GridLayout(2, 2));
        painelEntrada.add(new JLabel("Número 1:"));
        campo1 = new JTextField();
        painelEntrada.add(campo1);
        painelEntrada.add(new JLabel("Número 2:"));
        campo2 = new JTextField();
        painelEntrada.add(campo2);
        add(painelEntrada, BorderLayout.NORTH);

        JPanel painelBotoes = new JPanel(new GridLayout(1, 4));
        JButton soma = new JButton("+");
        JButton subtrai = new JButton("-");
        JButton multiplica = new JButton("*");
        JButton divide = new JButton("/");

        painelBotoes.add(soma);
        painelBotoes.add(subtrai);
        painelBotoes.add(multiplica);
        painelBotoes.add(divide);
        add(painelBotoes, BorderLayout.CENTER);

        JPanel painelResultado = new JPanel();
        resultado = new JLabel("Resultado: ");
        painelResultado.add(resultado);
        add(painelResultado, BorderLayout.SOUTH);

        soma.addActionListener(e -> calcular('+'));
        subtrai.addActionListener(e -> calcular('-'));
        multiplica.addActionListener(e -> calcular('*'));
        divide.addActionListener(e -> calcular('/'));

        setVisible(true);
    }

    private void calcular(char operacao) {
        try {
            double num1 = Double.parseDouble(campo1.getText());
            double num2 = Double.parseDouble(campo2.getText());
            double res = 0;

            switch (operacao) {
                case '+': res = num1 + num2; break;
                case '-': res = num1 - num2; break;
                case '*': res = num1 * num2; break;
                case '/': 
                    if (num2 == 0) {
                        resultado.setText("Erro: divisão por zero");
                        return;
                    }
                    res = num1 / num2; 
                    break;
            }

            resultado.setText("Resultado: " + res);
        } catch (NumberFormatException ex) {
            resultado.setText("Erro: entrada inválida");
        }
    }

    public static void main(String[] args) {
        new Calculadora();
    }
}