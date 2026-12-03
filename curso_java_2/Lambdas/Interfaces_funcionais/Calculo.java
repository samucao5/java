package Lambdas.Primeira_Funcao_lambda;

//a interface funcional so possui um metodo
@FunctionalInterface 
public interface Calculo {
    double executar(double a, double b);

    default String legal()
    {
        return "legal";
    }

    static String muitoLegal()
    {
        return "muito legal";
    }
}

