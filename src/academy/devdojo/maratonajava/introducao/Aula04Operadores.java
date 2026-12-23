package academy.devdojo.maratonajava.introducao;

public class Aula04Operadores {
    public static void main(String[] args) {
        // + - / *
        int number01 = 10;
        int number02 = 20;
        int sResult = number01 + number02;
        int mResult = number01 * number02;
        int dResult = number01 / number02; // não terá resultado correto, pois int não guarda casa decimal.
        double ddResult = number01 / number02; // não terá resultado correto, pois div de 2 int sempre será int.
        double ddcResult = number01 / (double) number02; // Fazer um cast poderá corrigir o problema.

        System.out.println("Números do exemplo: " +number01 + " e " +number02);
        System.out.println("Soma de int: " +sResult);
        System.out.println("Multiplicação de int: " +mResult);
        System.out.println("Divisão de int: " +dResult);
        System.out.println("Divisão de int com variável de resultado em double: " +ddResult);
        System.out.println("Divisão de int com um CAST e variável de resultado em double: " +ddcResult);

        // % Resto de divisão
        int pResto = 20 % 2;
        System.out.println("Resto da divisão: " +pResto);
        int iResto = 21 % 2;
        System.out.println("Resto da divisão: " +iResto);

        // < > <= >= == !=
        boolean isDezMaiorQueVinte = 10 > 20;
        boolean isDezMenorQueVinte = 10 < 20;
        boolean isDezIgualVinte = 10 == 20;
        boolean isDezIgualDez = 10 == 10;
        boolean isDezDiferenteDez = 10 != 10;

        System.out.println("isDezMaiorQueVinte " +isDezMaiorQueVinte);
        System.out.println("isDezMenorQueVinte " +isDezMenorQueVinte);
        System.out.println("isDezIgualVinte " +isDezIgualVinte);
        System.out.println("isDezIgualDez " +isDezIgualDez);
        System.out.println("isDezDiferenteDez " +isDezDiferenteDez);

        // Operadores lógicos: && (AND) || (OR) ! (NOT)
        int age = 29;
        float wage = 3500F;
        boolean isDentroDaLeiMenorQueTrinta = age < 30 && wage >= 3381;
        boolean isDentroDaLeiMaiorQueTrinta = age >= 30 && wage >= 4612;

        System.out.println("isDentroDaLeiMenorQueTrinta " +isDentroDaLeiMenorQueTrinta);
        System.out.println("isDentroDaLeiMaiorQueTrinta " +isDentroDaLeiMaiorQueTrinta);

        double valorTotalContaCorrente = 200;
        double valorTatalContaPoupanca = 10000;
        float valorPlay5 = 5000F;

        boolean isPlay5Compravel = valorTotalContaCorrente > valorPlay5 || valorTatalContaPoupanca > valorPlay5;

        System.out.println("isPlay5Compravel " +isPlay5Compravel);

        // Operadores de Atribuição: = += -= *= /= %=

        double bonus = 1800;
        bonus += 1000;  // é o mesmo que bonus = bonus + 1000
        bonus -= 1000;  // 1800
        bonus *= 2;     //3600
        bonus /= 2;     //1800
        bonus %= 2;     // resto 0
        System.out.println(bonus);

        //Incremento em +1
        int contador = 0;
        contador += 1;
        contador++;
        contador--;
        System.out.println(contador);
    }
}
