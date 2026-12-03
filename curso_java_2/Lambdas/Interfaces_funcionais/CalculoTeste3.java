package Lambdas.Primeira_Funcao_lambda;

import java.util.function.BinaryOperator;

public class CalculoTeste3 {
    
    // int -> Double não consegue

    public static void main(String[] args) {
        BinaryOperator<Double> calc = (x, y) -> 
    {
        return x + y;
    };

    System.out.println(calc.apply(2.5,3.2));

    calc = (x, y) -> x * y;
    System.out.println(calc.apply(5.0, 1.0));

    BinaryOperator<Integer> calc2 = (x,y) -> {return x + y;};
    System.out.println(calc2.apply(5, 10));

    calc2 = (x,y) -> x * y;

    System.out.println(calc2.apply(5, 5));
    }
}
