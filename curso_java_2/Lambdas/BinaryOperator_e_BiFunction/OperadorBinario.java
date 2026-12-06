package Lambdas.Primeira_Funcao_lambda;
import java.util.function.BinaryOperator;
import java.util.function.BiFunction;
import java.util.function.Function;

public class OperadorBinario {
    public static void main(String []args)
    {
        BinaryOperator<Double> media = (n1, n2) -> (n1 + n2)/2;
        System.out.println(media.apply(5.5, 4.3));

        BiFunction<Double, Double, String> resultado = 
        (n1, n2) -> ((n1 + n2) / 2) >= 7 ? "Aprovado" : "Reprovado"; 

        System.out.println(resultado.apply(9.7, 6.5));

        Function<Double, String> conceito = m -> m >= 7 ? "Aprovado" : "Reprovado";

        System.out.println(media.andThen(conceito).apply(6.43, 8.34));
    }
}
