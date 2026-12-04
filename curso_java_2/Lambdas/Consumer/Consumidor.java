package Lambdas.Primeira_Funcao_lambda;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class Consumidor {
    public static void main(String[] args) {
        Consumer<Produto> imprimirNome = p -> System.out.println(p.nome);

        Produto p1 = new Produto("Geladeira", 3422.12, 0.18);
        Produto p2 = new Produto("Picole", 3.50, 0.02);
        Produto p3 = new Produto("Canetinha", 10.00, 0.10);
        Produto p4 = new Produto("Violao", 120.34, 0.05);
        Produto p5 = new Produto("Baixo", 1500.34, 0.03);
        imprimirNome.accept(p1);

        List<Produto> produtos = Arrays.asList(p1, p2, p3, p4, p5);
        //ultilizando o consumer
        produtos.forEach(imprimirNome);
        
        //forma mais manual
        produtos.forEach(p -> System.out.println("Nome do produto: " + p.nome + " Preco do produto: R$ " + p.preco));

        //para funcionar vai ter que usar o toString no Produto
        produtos.forEach(System.out::println);
    }
}
