package Lambdas.Primeira_Funcao_lambda;
import java.util.function.Supplier;
import java.util.Arrays;
import java.util.List;

public class Fornecedor {
    public static void main(String[] args)
    {
        //() = tem que usar os parenteses pois ele não recebe paremetro
        Supplier<List<String>> umaLista = 
        () -> Arrays.asList("Samuel", "Joao", "Isa", "Maria");


        System.out.println(umaLista.get());

    }
}
