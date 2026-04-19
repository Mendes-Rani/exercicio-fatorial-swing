/**Programa que calcula o fatorial de um número selecionado em um JSpinner e exibe o resultado em um JLabel.
 * O programa utiliza um loop while para calcular o fatorial e atualiza a interface gráfica dinamicamente conforme o valor do JSpinner é alterado.
 * O resultado do fatorial é exibido no JLabel lblFatorial, e o JFrame é ajustado para acomodar o conteúdo atualizado.
 *
 */

package classes;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class ExercicioFatorial {
    private JSpinner spnValor;
    private JPanel painelMenu;
    private JLabel lblFatorial;
    private JPanel painelResultado;
    private JLabel lblFat;
    private JLabel lblResultado;
    private JFrame frame; // Variável de instância para o JFrame

    public ExercicioFatorial() {
        painelResultado.setVisible(false);

        // Inicializa o JFrame
        frame= new JFrame("Calcular Fatorial");

        // Configura o JSpinner para selecionar o número
        spnValor.setBounds(20, 20, 50, 20); // Define a posição e o tamanho do JSpinner

        // Define o modelo do JSpinner para aceitar apenas números inteiros entre 0 e 20, com um passo de 1
        spnValor.setModel(new SpinnerNumberModel(0, 0, 20, 1)); // Define o modelo do JSpinner (valor inicial, mínimo, máximo e passo)

        // Adiciona um ChangeListener ao JSpinner para calcular o fatorial quando o valor for alterado
        spnValor.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {

                int numero = Integer.parseInt(spnValor.getValue().toString()); // Obtém o valor selecionado no JSpinner e converte para inteiro
                //int numero = (int) spnValor.getValue(); // Obtém o valor selecionado no JSpinner
                long fatorial = 1; // Variável para armazenar o resultado do fatorial
                //utilizado a variavel long para armazenar o resultado do fatorial, pois o fatorial de números maiores pode exceder o limite de um inteiro
                int contador = numero;
                String s = "";

                lblFat.setText(numero + "!"); // Atualiza o texto do JLabel para mostrar o número selecionado e o símbolo de fatorial

                // Calcula o fatorial usando um loop while
                while(contador >= 1){
                    fatorial *= contador;

                    lblResultado.setText(Integer.toString(contador)); // Atualiza o texto do JLabel para mostrar o valor atual do contador durante o cálculo do fatorial

                    if(contador == 1){
                        // Se o contador for igual a 1, adiciona apenas o número ao string s, caso contrário, adiciona o número seguido de " x " para representar a multiplicação no cálculo do fatorial.
                        s += contador;
                    } else if(contador>1){
                        s += contador + " x ";
                    }
                    contador --;
                    // O loop continua multiplicando o valor atual de fatorial pelo contador e decrementando o contador até que ele seja menor que 1, momento em que o fatorial estará calculado.

                    lblResultado.setText(s + " = " + Long.toString(fatorial)); // Atualiza o texto do JLabel para mostrar a expressão do cálculo do fatorial e o resultado final

                }

                lblFatorial.setText(String.valueOf(fatorial)); // Atualiza o texto do JLabel para mostrar o resultado do fatorial

                painelResultado.setVisible(true); // Torna o painel de resultado visível para mostrar o resultado do fatorial


                frame.pack(); // Ajusta o tamanho do JFrame para acomodar o conteúdo atualizado
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                ExercicioFatorial fatorial = new ExercicioFatorial();
                fatorial.frame.setContentPane(fatorial.painelMenu); // Define o painel principal do JFrame como o painelMenu criado no construtor
                fatorial.frame.setLocationRelativeTo(null);
                fatorial.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                fatorial.frame.pack();
                fatorial.frame.setVisible(true);

            }
        });
    }
}
