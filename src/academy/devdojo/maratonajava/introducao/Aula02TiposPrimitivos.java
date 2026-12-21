package academy.devdojo.maratonajava.introducao;

public class Aula02TiposPrimitivos {
    public static void main (String[] args){
        //int, long, double, float, byte, short, boolean, char
        int age = 10;
        int bigNumber = (int) 10000000000L;
        long number = 100000;
        long numberCast = (long) 155.23;
        double wageDouble = 2000;
        float wageFloat = 2500;
        byte ageByte = 10;
        short ageShort = 10;
        boolean verdadeiro = true;
        boolean falso = false;
        char oneCharacter = 'M';
        char asciiTable = 87;
        char unicodeTable = '\u0041';
        String name = "Goku"; //String não é um tipo primitivo

        System.out.println(age);
        System.out.println("A idade é: " + age + " anos.");
        System.out.println(verdadeiro);

        System.out.println("Char 87 na tabela ASCII: " + asciiTable);
        System.out.println("Char 0041 na tabela unicode: " + unicodeTable);

        System.out.println("Cast deve ser utilizado um cuidado!");
        System.out.println("Cast de um int 10000000000: " + bigNumber);
        System.out.println("Cast de um long com decimal: " + numberCast);
        System.out.println("Meu nome é " +name);
    }
}
