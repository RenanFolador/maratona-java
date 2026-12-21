package academy.devdojo.maratonajava.introducao;

/*
Prática

Crie variáveis para os campos descritos abaixo entre <> e imprima a seguinte mensagem:

Eu <nome>, morando no endereço <endereço>,
confirmo que recebi o salário de <salario>, na data <data>
*/

public class Aula03TiposPrimitivosExercicios {
    public static void main(String[] args) {
        String name = "Son Goku";
        String adress = "Av Dragon Ball Z";
        double wage = 5431.12;
        String dateRecebimento = "21 de Dezembro de 2026";
        String result = "Eu, " +name +", morando no endereço " + adress + " confirmo que recebi o salário de R$ " + wage + ", na data " + dateRecebimento;

        //System.out.println("Eu, " +name +", morando no endereço " + adress + " confirmo que recebi o salário de R$ " + wage + ", na data " + dateRecebimento);
        System.out.println(result);
    }
}
