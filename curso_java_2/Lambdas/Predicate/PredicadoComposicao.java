package Lambdas.Primeira_Funcao_lambda;
import java.util.function.Predicate;

public class PredicadoComposicao {
    public static void main(String[] args) {
        
        Predicate<Integer> isPar = num -> num % 2 == 0;
        Predicate<Integer> isTresDigitos = num -> num >= 100 && num <= 999;

        System.out.println(isPar.test(32));
        System.out.println(isTresDigitos.test(30));

        //.and == &&
        //.or = ||
        //.negate == ! 

        System.out.println(isPar.and(isTresDigitos).negate().test(125));
        System.out.println(isPar.or(isTresDigitos).test(125));
    }
}
