package academy.devdojo.maratonajava.introducao;

public class Aula05EstruturasCondicionais03 {
    public static void main(String[] args) {
        //Operador Ternário
        //Doar se salario > 5000

        double salario = 5500;
        String mensagemDoar = "Eu vou doar 500 reais.";
        String mensagemNaoDoar = "Ainda não tenho condições.";

        // estrutura do operador ternário (condicao) ? verdadeiro : falso

//        String resultado = (salario > 5000) ? mensagemDoar : mensagemNaoDoar;
        String resultado = (salario > 5000) ? "Eu vou doar 500 reais." : "Ainda não tenho condições.";

        System.out.println(resultado);

    }

}
