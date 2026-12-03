package Lambdas.Primeira_Funcao_lambda;

public class CalculoTeste2 {
    public static void main(String[] args) 
    {
        
    Calculo calc = (x, y) -> 
    {
        return x + y;
    };

    System.out.println(calc.executar(2,3));

    calc = (x, y) -> x * y;
    System.out.println(calc.executar(5, 1));

    System.out.println(calc.legal());

    System.out.println(Calculo.muitoLegal());
    }
}
