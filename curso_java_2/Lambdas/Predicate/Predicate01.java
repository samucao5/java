package Lambdas.Primeira_Funcao_lambda;

import java.util.function.Predicate;

public class Predicate01 {
    public static void main(String[] args) {
        Predicate<Produto> isCaro = prod -> (prod.preco * (1 - prod.desconto)) >= 750;
        
        Produto produto = new Produto("celular", 1000, 0.16);
        System.out.println(isCaro.test(produto));
    }
}
