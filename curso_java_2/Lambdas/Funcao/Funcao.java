package Lambdas.Primeira_Funcao_lambda;

import java.util.function.Function;

public class Funcao
{
    public static void main(String[] args) {
        Function<Integer, String> parOuImpar = numero -> numero % 2 == 0 ? "Par" : "impar";

        System.out.println(parOuImpar.apply(5));

        Function<String, String> oResultadoE = valor -> "O resultado é: " + valor;

        Function<String, String> empolgado = valor -> valor + "!!!";

        //andThen -> ou então

        String resultadoFinal = parOuImpar
        .andThen(oResultadoE)
        .andThen(empolgado)
        .apply(5);

        System.out.println(resultadoFinal);
    }
}