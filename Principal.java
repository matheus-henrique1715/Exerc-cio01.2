package view;
import javax.swing.JOptionPane;

import controller.Operacao;
public class Principal {

	public static void main(String[] args) {
		Operacao operacao = new Operacao();
		int a, b, soma = 0;
		a = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor de a: "));
		b = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor de b: "));
		System.out.println("" + a + " x " + b + " = " + operacao.multiplicacao(a, b, soma));
	}
}
