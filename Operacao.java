package controller;

public class Operacao {
	public Operacao()
	{
		super();
	}
	public int multiplicacao(int a, int b, int soma)
	{
		if (b > 0)
		{
			soma = soma + a;
			return multiplicacao(a, b - 1, soma); // chamada de passo: decrementa o valor de b em 1
		}
		else
		{
			if ((a == 0 || b == 0) && soma == 0)
			{
				return 0;
			}
			else //condiçao de parada: b = 0
			{
				return soma;
			}
		}
	}

}
