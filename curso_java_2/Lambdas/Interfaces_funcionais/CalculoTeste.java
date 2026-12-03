package Lambdas.Primeira_Funcao_lambda;

public class CalculoTeste {
    public static void main(String[] args) {
        
        Calculo calculo = new soma();
        System.out.println(calculo.executar(2,3));

        calculo = new Multiplicar();
        System.out.println(calculo.executar(5.23,2));

        System.out.println(calculo.legal());

        System.out.println(Calculo.muitoLegal());
    }
}
