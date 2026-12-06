package Lambdas.Primeira_Funcao_lambda;
import java.util.function.UnaryOperator;

public class OperadorUnario {
    public static void main(String []args)
    {
        UnaryOperator<Integer> maisDois = n -> n + 2;
        UnaryOperator<Integer> vezesDois = n -> n * 2;
        UnaryOperator<Integer> aoQuadrado = n -> n * n;

        int resultado = maisDois
        .andThen(vezesDois)
        .andThen(aoQuadrado)
        .apply(5);

        System.out.println(resultado);
        //compose: ele começa de tras para frente apply(5) -> maisDois -> vezesDois -> aoQuadrado
        int resultado2 = aoQuadrado
        .compose(vezesDois)
        .compose(maisDois)
        .apply(5);

        System.out.println(resultado2);
    }
}
